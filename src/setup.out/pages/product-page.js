
(function(){
  class ProductPageComponent {
    selectedProduct = null;
    products = [
            { id: 1, name: "Laptop", description: "High performance laptop" },
            { id: 2, name: "Phone", description: "Latest smartphone" },
            { id: 3, name: "Tablet", description: "Portable and powerful tablet" }
        ];
    onProductSelected(product) {
      this.selectedProduct = product; this.renderProductDetails();
    
    }
    renderProductList() {
      const listEl = document.getElementById('product-list');listEl.innerHTML = '';this.products.forEach(product => {const item = document.createElement('div');item.textContent = product.name;item.onclick = () => this.onProductSelected(product);listEl.appendChild(item);});
    
    }
    renderProductDetails() {
      const detailsEl = document.getElementById('product-details');const sectionEl = document.getElementById('product-details-section');if(this.selectedProduct) {sectionEl.style.display = 'block';detailsEl.innerHTML = `<p><strong>ID:</strong> ${this.selectedProduct.id}</p><p><strong>Name:</strong> ${this.selectedProduct.name}</p><p><strong>Description:</strong> ${this.selectedProduct.description}</p>`;} else { sectionEl.style.display = 'none'; detailsEl.innerHTML=''; }
    
    }
    init() {
      this.renderProductList();
    
    }
  }
  document.addEventListener('DOMContentLoaded', () => {const component = new ProductPageComponent();component.init();});
})();
