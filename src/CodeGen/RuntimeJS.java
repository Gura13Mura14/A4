package CodeGen;

public class RuntimeJS {
    public static String content() {
        return """
// == Mini runtime for generated pages ==
(function(){
  function evalIn(scope, code) {
    // بيوحّد state + scope المحلي (ngFor variables)
    try {
      return Function("with(this) { return (" + code + "); }").call(scope);
    } catch(e) {
      console.warn("Eval error in", code, e);
      return undefined;
    }
  }

  function setByPath(root, path, value) {
    if (!path) return;
    const parts = path.split('.');
    let obj = root;
    for (let i=0; i<parts.length-1; i++) {
      const k = parts[i].trim();
      if (!(k in obj)) obj[k] = {};
      obj = obj[k];
    }
    obj[parts[parts.length-1].trim()] = value;
  }

  function bindInterpolations(node, scope) {
    // يمسك نصوص فيها {{ expr }} ويحوّلها
    const walker = document.createTreeWalker(node, NodeFilter.SHOW_TEXT, null);
    const textNodes = [];
    while (walker.nextNode()) textNodes.push(walker.currentNode);
    textNodes.forEach(tn => {
      const raw = tn.nodeValue;
      if (!raw || raw.indexOf("{{") === -1) return;
      const parts = raw.split(/(\\{\\{[^}]+\\}\\})/g);
      const frag = document.createDocumentFragment();
      parts.forEach(p => {
        if (p.startsWith("{{") && p.endsWith("}}")) {
          const expr = p.slice(2, -2).trim();
          const span = document.createElement("span");
          span.textContent = evalIn(scope, expr) ?? "";
          frag.appendChild(span);
        } else {
          frag.appendChild(document.createTextNode(p));
        }
      });
      tn.parentNode.replaceChild(frag, tn);
    });
  }

  function applyDirectives(el, scope) {
    // *ngIf
    const ifAttr = el.getAttribute("*ngIf");
    if (ifAttr != null) {
      const ok = !!evalIn(scope, ifAttr);
      if (!ok) {
        el.remove();
        return false; // لا تكمّل على أولاده
      }
      el.removeAttribute("*ngIf");
    }

    // *ngFor
    const forAttr = el.getAttribute("*ngFor");
    if (forAttr != null) {
      const m = /let\\s+(\\w+)\\s+of\\s+(.+)/.exec(forAttr);
      el.removeAttribute("*ngFor");
      if (!m) return true;
      const varName = m[1];
      const list = evalIn(scope, m[2]) || [];
      const parent = el.parentNode;
      const anchor = document.createComment("for-anchor");
      parent.insertBefore(anchor, el);
      parent.removeChild(el);
      list.forEach((item, i) => {
        const clone = el.cloneNode(true);
        const childScope = Object.assign({}, scope);
        childScope[varName] = item;
        childScope.$index = i;
        hydrateElement(clone, childScope);
        parent.insertBefore(clone, anchor);
      });
      return false; // خلّصنا (الأولاد عولجوا ضمن hydrateElement أثناء الاستنساخ)
    }

    return true;
  }

  function bindAttributes(el, scope) {
    // [prop], (event), [(ngModel)], [routerLink]
    // نجمع لائحة النسخ لتفادي التعديل أثناء iteration
    const attrs = Array.from(el.attributes || []);
    attrs.forEach(attr => {
      const name = attr.name, value = attr.value;

      // [(ngModel)]
      if (name.startsWith("[( ") || name.startsWith("[(")) {
        const prop = name.slice(2, -2).trim();
        if (prop === "ngModel") {
          // قيمته عبارة عن path (مثلاً product.name)
          const current = evalIn(scope, value);
          if ("value" in el) el.value = current ?? "";
          el.addEventListener("input", e => {
            // أولاً جرّب تكتب ضمن scope، وإن ما ضبط اكتب ضمن state
            try { setByPath(scope, value, e.target.value); }
            catch(_e){ setByPath(window.state || scope, value, e.target.value); }
          });
          el.removeAttribute(attr.name);
          return;
        }
      }

      // [routerLink]
      if ((name === "[routerLink]") || (name === "routerLink")) {
        let link = value;
        if (name === "[routerLink]") link = evalIn(scope, value);
        if (Array.isArray(link)) link = "#" + link.join("/");
        else link = "#" + link;
        el.setAttribute("href", link);
        el.addEventListener("click", (e) => {
          if (el.tagName.toLowerCase() === "a") {
            e.preventDefault();
            location.hash = link;
          }
        });
        el.removeAttribute(attr.name);
        return;
      }

      // [prop]
      if (name.startsWith("[") && name.endsWith("]")) {
        const prop = name.slice(1,-1).trim();
        const v = evalIn(scope, value);
        try {
          if (prop in el) el[prop] = v;
          else el.setAttribute(prop, v);
        } catch(_e) { el.setAttribute(prop, v); }
        el.removeAttribute(attr.name);
        return;
      }

      // (event)
      if (name.startsWith("(") && name.endsWith(")")) {
        const evt = name.slice(1,-1).trim();
        const code = value; // مثال: deleteProduct() أو save()
        el.addEventListener(evt, function(e){
          // منسوي scope.localEvent = e لو احتجتها
          const s = Object.assign({event:e}, scope);
          evalIn(s, code);
        });
        el.removeAttribute(attr.name);
        return;
      }
    });
  }

  function hydrateElement(el, scope) {
    // 1) توجيهات على العنصر
    const proceed = applyDirectives(el, scope);
    if (!proceed) return;

    // 2) نصوص مع {{ }}
    bindInterpolations(el, scope);

    // 3) خصائص وأحداث وربط ثنائي الاتجاه
    bindAttributes(el, scope);

    // 4) أولاد
    const children = Array.from(el.children || []);
    children.forEach(ch => hydrateElement(ch, scope));
  }

  function hydrate(root, state) {
    const scope = Object.assign({}, state); // يبدأ بالـ state
    // مرّر على كل العناصر داخل root
    const all = root.querySelectorAll("*");
    // عالج من الأعلى للأسفل
    Array.from(all).forEach(el => {
      if (!document.contains(el)) return; // يمكن يكون انشال بسبب ngIf/ngFor
      hydrateElement(el, scope);
    });
  }

  // شغّل تلقائياً
  window.__genHydrate = function(){
    window.state = window.state || {};
    hydrate(document, window.state);
  };
  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", window.__genHydrate);
  } else {
    window.__genHydrate();
  }
})();
""";
    }
}
