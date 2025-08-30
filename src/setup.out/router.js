// مصفوفة Routes
const routes = {
  "/list": () => {
    document.getElementById("app").innerHTML = window.page1Html;
    if (window.__genHydrate) window.__genHydrate();
  },
  "/add": () => {
    document.getElementById("app").innerHTML = window.addProductHtml;
    if (window.__genHydrate) window.__genHydrate();
  },
  "/product/:id": (id) => {
    document.getElementById("app").innerHTML = window.productDetailHtml;
    window.state = window.state || {};
    window.state.productId = id;
    if (window.__genHydrate) window.__genHydrate();
  }
};

// تابع للتعامل مع تغيير hash
function router() {
  const hash = location.hash.slice(1) || "/list";

  // تحقق من وجود route مباشرة
  if (routes[hash]) {
    routes[hash]();
  } else {
    // تحقق إذا كان path يحتوي :id
    const match = hash.match(/^\/product\/(\d+)$/);
    if (match) {
      routes["/product/:id"](match[1]);
    } else {
      routes["/list"]();
    }
  }
}

// ربط أحداث التنقل
window.addEventListener("hashchange", router);
window.addEventListener("load", router);
