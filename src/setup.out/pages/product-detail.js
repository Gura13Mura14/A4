
(function(){
  const products = [
    { id: 1, name: "Laptop", description: "High performance laptop", image: "https://via.placeholder.com/150" },
    { id: 2, name: "Phone", description: "Smartphone with great camera", image: "https://via.placeholder.com/150" },
    { id: 3, name: "Tablet", description: "Lightweight tablet with HD screen", image: "https://via.placeholder.com/150" }
  ];
  
  const params = new URLSearchParams(window.location.search);
  const productId = Number(params.get("id")) || 1;
  let product = products.find(p => p.id === productId);
  const container = document.getElementById("product-container");
  
  function renderProductDetails() {
    if (!product) { container.innerHTML = "<p>🚫 المنتج غير موجود.</p>"; return; }
    container.innerHTML = `
      <div class="product-detail">
        <h2>${product.name}</h2>
        <img src="${product.image}" alt="${product.name}" />
        <p>${product.description}</p>
        <button class="btn delete" id="deleteBtn">🗑️ Delete Product</button>
        <button class="btn edit" id="editBtn">✏️ Edit Product</button>
      </div>
    `;
  
    document.getElementById("deleteBtn").addEventListener("click", () => {
      if (confirm("هل أنت متأكد أنك تريد حذف هذا المنتج؟")) {
        alert("تم حذف المنتج: " + product.name);
        container.innerHTML = "<p>🚫 المنتج غير موجود.</p>";
      }
    });
  
    document.getElementById("editBtn").addEventListener("click", () => {
      const newName = prompt('أدخل اسم المنتج الجديد:', product.name);
      const newDescription = prompt('أدخل وصف المنتج الجديد:', product.description);
      const newImage = prompt('أدخل رابط صورة المنتج الجديدة:', product.image);
  
      if (newName) product.name = newName;
      if (newDescription) product.description = newDescription;
      if (newImage) product.image = newImage;
  
      renderProductDetails(); // إعادة العرض بعد التعديل
    });
  }
  
  renderProductDetails();
})();
