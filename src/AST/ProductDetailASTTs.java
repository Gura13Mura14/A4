package AST;

import java.util.List;

public class ProductDetailASTTs {
    public static final List<ASTNode> nodes = List.of(
            new RawCode(
                    "const products = [\n" +
                            "  { id: 1, name: \"Laptop\", description: \"High performance laptop\", image: \"https://via.placeholder.com/150\" },\n" +
                            "  { id: 2, name: \"Phone\", description: \"Smartphone with great camera\", image: \"https://via.placeholder.com/150\" },\n" +
                            "  { id: 3, name: \"Tablet\", description: \"Lightweight tablet with HD screen\", image: \"https://via.placeholder.com/150\" }\n" +
                            "];\n" +
                            "\n" +
                            "const params = new URLSearchParams(window.location.search);\n" +
                            "const productId = Number(params.get(\"id\")) || 1;\n" +
                            "let product = products.find(p => p.id === productId);\n" +
                            "const container = document.getElementById(\"product-container\");\n" +
                            "\n" +
                            "function renderProductDetails() {\n" +
                            "  if (!product) { container.innerHTML = \"<p>🚫 المنتج غير موجود.</p>\"; return; }\n" +
                            "  container.innerHTML = `\n" +
                            "    <div class=\"product-detail\">\n" +
                            "      <h2>${product.name}</h2>\n" +
                            "      <img src=\"${product.image}\" alt=\"${product.name}\" />\n" +
                            "      <p>${product.description}</p>\n" +
                            "      <button class=\"btn delete\" id=\"deleteBtn\">🗑️ Delete Product</button>\n" +
                            "      <button class=\"btn edit\" id=\"editBtn\">✏️ Edit Product</button>\n" +
                            "    </div>\n" +
                            "  `;\n" +
                            "\n" +
                            "  document.getElementById(\"deleteBtn\").addEventListener(\"click\", () => {\n" +
                            "    if (confirm(\"هل أنت متأكد أنك تريد حذف هذا المنتج؟\")) {\n" +
                            "      alert(\"تم حذف المنتج: \" + product.name);\n" +
                            "      container.innerHTML = \"<p>🚫 المنتج غير موجود.</p>\";\n" +
                            "    }\n" +
                            "  });\n" +
                            "\n" +
                            "  document.getElementById(\"editBtn\").addEventListener(\"click\", () => {\n" +
                            "    const newName = prompt('أدخل اسم المنتج الجديد:', product.name);\n" +
                            "    const newDescription = prompt('أدخل وصف المنتج الجديد:', product.description);\n" +
                            "    const newImage = prompt('أدخل رابط صورة المنتج الجديدة:', product.image);\n" +
                            "\n" +
                            "    if (newName) product.name = newName;\n" +
                            "    if (newDescription) product.description = newDescription;\n" +
                            "    if (newImage) product.image = newImage;\n" +
                            "\n" +
                            "    renderProductDetails(); // إعادة العرض بعد التعديل\n" +
                            "  });\n" +
                            "}\n" +
                            "\n" +
                            "renderProductDetails();"
            )
    );
}
