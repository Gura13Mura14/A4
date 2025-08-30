
(function(){
  let products = [
      { id: 1, name: "منتج 1", image: "https://via.placeholder.com/50" },
      { id: 2, name: "منتج 2", image: "https://via.placeholder.com/50" },
      { id: 3, name: "منتج 3", image: "https://via.placeholder.com/50" }
  ];
  let productListEl = document.getElementById("productList");
  function renderProducts() {
    productListEl.innerHTML = '';
    products.forEach(function(product) {
        const li = document.createElement('li');
        const a = document.createElement('a');
        a.href = 'product-detail.html?id=' + product.id;
        a.innerHTML = '<img src="' + product.image + '" alt="' + product.name + '"> ' + product.name;
        li.appendChild(a);
        productListEl.appendChild(li);
    });
  
  }
  document.addEventListener('DOMContentLoaded', function() {
      renderProducts();
      // إضافة زر الإضافة بعد التحميل
      const addBtn = document.createElement('button');
      addBtn.textContent = 'إضافة منتج';
      addBtn.addEventListener('click', function() {
          window.location.href = 'add-product.html';
      });
      document.querySelector('.product-list').prepend(addBtn);
  });
})();
