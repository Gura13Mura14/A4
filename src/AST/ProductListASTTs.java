package AST;

import java.util.List;

public class ProductListASTTs {

    public static final List<ASTNode> nodes;

    static {
        // ===== تعريف المصفوفة products =====
        VariableDeclaration productsVar = new VariableDeclaration(
                null,
                null,
                "products",
                null,
                new RawCode(
                        "[\n" +
                                "    { id: 1, name: \"منتج 1\", image: \"https://via.placeholder.com/50\" },\n" +
                                "    { id: 2, name: \"منتج 2\", image: \"https://via.placeholder.com/50\" },\n" +
                                "    { id: 3, name: \"منتج 3\", image: \"https://via.placeholder.com/50\" }\n" +
                                "]"
                ),
                null
        );

        // ===== تعريف UL =====
        VariableDeclaration productListElVar = new VariableDeclaration(
                null,
                null,
                "productListEl",
                null,
                new RawCode("document.getElementById(\"productList\")"),
                null
        );

        // ===== دالة renderProducts مع رابط التفاصيل =====
        Block renderBlock = new Block();
        renderBlock.addStatement(new Statement(new RawCode(
                "productListEl.innerHTML = '';\n" +
                        "products.forEach(function(product) {\n" +
                        "    const li = document.createElement('li');\n" +
                        "    const a = document.createElement('a');\n" +
                        "    a.href = 'product-detail.html?id=' + product.id;\n" +
                        "    a.innerHTML = '<img src=\"' + product.image + '\" alt=\"' + product.name + '\"> ' + product.name;\n" +
                        "    li.appendChild(a);\n" +
                        "    productListEl.appendChild(li);\n" +
                        "});"
        )));
        FunctionDeclaration renderProductsFunc = new FunctionDeclaration("renderProducts", null, "void", renderBlock);

        // ===== زر إضافة منتج =====
        VariableDeclaration addButtonVar = new VariableDeclaration(
                null,
                null,
                "addBtn",
                null,
                new RawCode(
                        "const addBtn = document.createElement('button');\n" +
                                "addBtn.textContent = 'إضافة منتج';\n" +
                                "addBtn.addEventListener('click', function() {\n" +
                                "    window.location.href = 'add-product.html';\n" +
                                "});\n" +
                                "document.querySelector('.product-list').prepend(addBtn);"
                ),
                null
        );

        // ===== استدعاء renderProducts عند التحميل =====
        Statement callRender = new Statement(new RawCode(
                "document.addEventListener('DOMContentLoaded', function() {\n" +
                        "    renderProducts();\n" +
                        "    // إضافة زر الإضافة بعد التحميل\n" +
                        "    const addBtn = document.createElement('button');\n" +
                        "    addBtn.textContent = 'إضافة منتج';\n" +
                        "    addBtn.addEventListener('click', function() {\n" +
                        "        window.location.href = 'add-product.html';\n" +
                        "    });\n" +
                        "    document.querySelector('.product-list').prepend(addBtn);\n" +
                        "});"
        ));

        // ===== تجميع كل العناصر في قائمة nodes =====
        nodes = List.of(
                productsVar,
                productListElVar,
                renderProductsFunc,
                callRender
        );
    }
}
