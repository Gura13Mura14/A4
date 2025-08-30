window.page1Html = `
<div class="product-list">
  <h2>Product List</h2>
  <ul>
    <li *ngFor="let product of products">
      <a [routerLink]="['/product', product.id]">
        <img [src]="product.image" alt="{{ product.name }}" />
        <span>{{ product.name }}</span>
      </a>
    </li>
  </ul>
</div>
`;

(function(){
  function evalIn(scope, code) {
    try { return Function("with(this) { return (" + code + "); }").call(scope); }
    catch(e) { console.warn("Eval error in", code, e); return undefined; }
  }

  function setByPath(root, path, value) {
    if (!path) return;
    const parts = path.split('.');
    let obj = root;
    for (let i=0; i<parts.length-1; i++) { if (!(parts[i] in obj)) obj[parts[i]]={}; obj=obj[parts[i]]; }
    obj[parts[parts.length-1]]=value;
  }

  function bindInterpolations(node, scope) {
    const walker = document.createTreeWalker(node, NodeFilter.SHOW_TEXT, null);
    const textNodes = [];
    while(walker.nextNode()) textNodes.push(walker.currentNode);
    textNodes.forEach(tn=>{
      const raw=tn.nodeValue;
      if(!raw||raw.indexOf("{{")===-1) return;
      const parts=raw.split(/(\{\{[^}]+\}\})/g);
      const frag=document.createDocumentFragment();
      parts.forEach(p=>{
        if(p.startsWith("{{")&&p.endsWith("}}")){
          const expr=p.slice(2,-2).trim();
          const span=document.createElement("span");
          span.textContent=evalIn(scope,expr)??"";
          frag.appendChild(span);
        } else frag.appendChild(document.createTextNode(p));
      });
      tn.parentNode.replaceChild(frag,tn);
    });
  }

  function bindAttributes(el, scope){
    const attrs=Array.from(el.attributes||[]);
    attrs.forEach(attr=>{
      const name=attr.name, value=attr.value;
      if(name.startsWith("[(")&&name.endsWith(")]")){
        const prop=name.slice(2,-2).trim();
        if(prop==="ngModel"){ const current=evalIn(scope,value); if("value" in el) el.value=current??""; el.addEventListener("input", e=>{try{setByPath(scope,value,e.target.value)}catch(_e){setByPath(window.state||scope,value,e.target.value)}}); el.removeAttribute(attr.name); return; }
      }
      if(name==="[routerLink]"||name==="routerLink"){ let link=name==="[routerLink]"?evalIn(scope,value):value; if(Array.isArray(link)) link="#" + link.join("/"); else link="#" + link; el.setAttribute("href",link); el.addEventListener("click",e=>{if(el.tagName.toLowerCase()==="a"){e.preventDefault(); location.hash=link}}); el.removeAttribute(attr.name); return; }
      if(name.startsWith("[")&&name.endsWith("]")){ const prop=name.slice(1,-1).trim(); const v=evalIn(scope,value); try{if(prop in el) el[prop]=v; else el.setAttribute(prop,v)}catch(_e){el.setAttribute(prop,v)} el.removeAttribute(attr.name); return; }
      if(name.startsWith("(")&&name.endsWith(")")){ const evt=name.slice(1,-1).trim(); el.addEventListener(evt,e=>evalIn(Object.assign({event:e},scope),value)); el.removeAttribute(attr.name); return; }
    });
  }

  function hydrateElement(el,scope){
    bindAttributes(el,scope);
    bindInterpolations(el,scope);
    Array.from(el.children||[]).forEach(ch=>hydrateElement(ch,scope));
  }

  window.__genHydrate = function(){
    const scope=window.state||{};
    const root=document.getElementById("app");
    hydrateElement(root,scope);
  }
})();
