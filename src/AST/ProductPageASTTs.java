package AST;

import java.util.List;

public class ProductPageASTTs{
    public static final List<ASTNode> nodes = List.of(

            // === تعريف class ProductPageComponent ===
            new ClassDeclaration(null, "ProductPageComponent", null) {{

                addMember(new ClassMember(new PropertyDeclaration(
                        null,
                        new Property("selectedProduct", null),
                        new RawCode("null"),
                        null
                )));

                addMember(new ClassMember(new PropertyDeclaration(
                        null,
                        new Property("products", null),
                        new RawCode("""
                        [
                            { id: 1, name: "Laptop", description: "High performance laptop" },
                            { id: 2, name: "Phone", description: "Latest smartphone" },
                            { id: 3, name: "Tablet", description: "Portable and powerful tablet" }
                        ]
                    """),
                        null
                )));

                // onProductSelected(product)
                ParameterList p1 = new ParameterList();
                p1.addParameter(new Parameter("product", null));

                addMember(new ClassMember(new MethodDeclaration(
                        "onProductSelected",
                        null,
                        p1,
                        null,
                        new Block() {{
                            addStatement(new Statement(new RawCode(
                                    "this.selectedProduct = product; this.renderProductDetails();"
                            )));
                        }},
                        false,
                        false
                )));

                // renderProductList()
                addMember(new ClassMember(new MethodDeclaration(
                        "renderProductList",
                        null,
                        new ParameterList(),
                        null,
                        new Block() {{
                            addStatement(new Statement(new RawCode(
                                    "const listEl = document.getElementById('product-list');" +
                                            "listEl.innerHTML = '';" +
                                            "this.products.forEach(product => {" +
                                            "const item = document.createElement('div');" +
                                            "item.textContent = product.name;" +
                                            "item.onclick = () => this.onProductSelected(product);" +
                                            "listEl.appendChild(item);" +
                                            "});"
                            )));
                        }},
                        false,
                        false
                )));

                // renderProductDetails()
                addMember(new ClassMember(new MethodDeclaration(
                        "renderProductDetails",
                        null,
                        new ParameterList(),
                        null,
                        new Block() {{
                            addStatement(new Statement(new RawCode(
                                    "const detailsEl = document.getElementById('product-details');" +
                                            "const sectionEl = document.getElementById('product-details-section');" +
                                            "if(this.selectedProduct) {" +
                                            "sectionEl.style.display = 'block';" +
                                            "detailsEl.innerHTML = `<p><strong>ID:</strong> ${this.selectedProduct.id}</p>" +
                                            "<p><strong>Name:</strong> ${this.selectedProduct.name}</p>" +
                                            "<p><strong>Description:</strong> ${this.selectedProduct.description}</p>`;" +
                                            "} else { sectionEl.style.display = 'none'; detailsEl.innerHTML=''; }"
                            )));
                        }},
                        false,
                        false
                )));

                // init() method
                addMember(new ClassMember(new MethodDeclaration(
                        "init",
                        null,
                        new ParameterList(),
                        null,
                        new Block() {{
                            addStatement(new Statement(new RawCode("this.renderProductList();")));
                        }},
                        false,
                        false
                )));
            }},

            // === إنشاء instance وتشغيل init بعد DOMContentLoaded ===
            new RawCode(
                    "document.addEventListener('DOMContentLoaded', () => {" +
                            "const component = new ProductPageComponent();" +
                            "component.init();" +
                            "});"
            )
    );
}
