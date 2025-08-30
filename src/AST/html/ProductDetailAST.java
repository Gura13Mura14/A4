package AST.html;

import AST.ASTNode;
import java.util.List;

public class ProductDetailAST {
    public static final List<ASTNode> nodes = List.of(
            new HtmlElement(
                    "div",
                    List.of(new HtmlAttribute("id", "product-container")),
                    List.of()
            ),
            new HtmlElement(
                    "script",
                    List.of(new HtmlAttribute("src", "product-detail.js")),
                    null
            )
    );
}
