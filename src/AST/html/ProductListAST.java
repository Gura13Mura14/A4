package AST.html;

import AST.ASTNode;
import java.util.List;

public class ProductListAST {
    public static final List<ASTNode> nodes = List.of(
            new HtmlElement(
                    "div",
                    List.of(new HtmlAttribute("class", "product-list")),
                    List.of(
                            new HtmlElement(
                                    "h2",
                                    null,
                                    List.of(new TextNode("قائمة المنتجات"))
                            ),
                            new HtmlElement(
                                    "ul",
                                    List.of(new HtmlAttribute("id", "productList")),
                                    List.of(
                                            // المنتجات ستظهر هنا ديناميكيًا عبر JS
                                    )
                            )
                    )
            ),
            // ربط JS
            new HtmlElement(
                    "script",
                    List.of(new HtmlAttribute("src", "../pages/product-list.js")),
                    null
            )
    );
}
