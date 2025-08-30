
(function(){
  class AddProduct {
    product = { id:0, name:'', image:'', description:'' };
    isEdit = false;
    constructor(service, router) {
      this.service = service;
      this.router = router;
    
    }
    init(id) {
      if (id) {
        const existing = this.service.getProductById(id);
        if (existing) { this.product = { ...existing }; this.isEdit = true; }
      }
    
    }
    save() {
      if (this.isEdit) {
          this.service.updateProduct(this.product);
      } else {
          // توليد id جديد
          this.product.id = this.service.getNextProductId();
          this.service.addProduct(this.product);
      }
      // بعد الحفظ، إعادة التوجيه إلى صفحة الليست
      window.location.href = 'product-list.html';
    
    }
  }
})();
