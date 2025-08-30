package AST.html;

import AST.ASTNode;

import java.util.List;

public class AddProductAST {
    public static final List<ASTNode> nodes = List.of(
            new HtmlElement("h2", null, List.of(
                    new TextNode("Add / Edit Product")
            )),
            new HtmlElement("form",
                    List.of(
                            new HtmlAttribute("action", "/save"),
                            new HtmlAttribute("method", "POST")
                    ),
                    List.of(
                            new HtmlElement("label", null, List.of(new TextNode("Name:"))),
                            new HtmlElement("input", List.of(
                                    new HtmlAttribute("name", "name"),
                                    new HtmlAttribute("required", null)
                            ), List.of()),
                            new HtmlElement("br", null, null),
                            new HtmlElement("br", null, null),
                            new HtmlElement("label", null, List.of(new TextNode("Image (path):"))),
                            new HtmlElement("input", List.of(
                                    new HtmlAttribute("name", "image")
                            ), List.of()),
                            new HtmlElement("br", null, null),
                            new HtmlElement("br", null, null),
                            new HtmlElement("label", null, List.of(new TextNode("Description:"))),
                            new HtmlElement("textarea", List.of(
                                    new HtmlAttribute("name", "description")
                            ), List.of()),
                            new HtmlElement("br", null, null),
                            new HtmlElement("br", null, null),
                            new HtmlElement("button", List.of(new HtmlAttribute("type", "submit")), List.of(
                                    new TextNode("Add ")
                            ))
                    )
            )
    );
}
