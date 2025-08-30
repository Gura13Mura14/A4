package AST.html;

import AST.ASTNode;
import java.util.List;

public class ProductPageAST {
    public static final List<ASTNode> nodes = List.of(
            new HtmlElement("div", List.of(new HtmlAttribute("class", "app-container")), List.of(
                    new HtmlElement("div", List.of(new HtmlAttribute("class", "section-container")), List.of(
                            new HtmlElement("div", List.of(new HtmlAttribute("class", "section-title")), List.of(
                                    new TextNode(" Product List ")
                            )),
                            new HtmlElement("div", List.of(new HtmlAttribute("id", "product-list")), List.of())
                    )),
                    new HtmlElement("div", List.of(
                            new HtmlAttribute("class", "section-container"),
                            new HtmlAttribute("id", "product-details-section"),
                            new HtmlAttribute("style", "display:none;")
                    ), List.of(
                            new HtmlElement("div", List.of(new HtmlAttribute("class", "section-title")), List.of(
                                    new TextNode(" Product Details ")
                            )),
                            new HtmlElement("div", List.of(new HtmlAttribute("id", "product-details")), List.of())
                    ))
            ))
    );
}
