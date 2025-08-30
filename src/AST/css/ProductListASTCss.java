package AST.css;

import java.util.List;

public class ProductListASTCss {
    public static final Stylesheet css = new Stylesheet(List.of(
            new CssRule(
                    List.of(List.of("class:product-list", "element:ul")),
                    List.of(
                            new CssDeclaration("list-style", List.of("none")),
                            new CssDeclaration("padding", List.of("0"))
                    )
            ),
            new CssRule(
                    List.of(List.of("class:product-list", "element:li")),
                    List.of(
                            new CssDeclaration("margin", List.of("10px", "0")),
                            new CssDeclaration("display", List.of("block")),
                            new CssDeclaration("padding", List.of("10px")),
                            new CssDeclaration("background-color", List.of("#fff")),
                            new CssDeclaration("border", List.of("1px solid #ddd")),
                            new CssDeclaration("cursor", List.of("pointer")),
                            new CssDeclaration("transition", List.of("background-color 0.2s ease"))
                    )
            ),
            new CssRule(
                    List.of(List.of("class:product-list", "element:li", "pseudo:hover")),
                    List.of(
                            new CssDeclaration("background-color", List.of("#f0f0f0"))
                    )
            ),
            new CssRule(
                    List.of(List.of("class:product-list", "element:img")),
                    List.of(
                            new CssDeclaration("width", List.of("70px")),
                            new CssDeclaration("height", List.of("70px")),
                            new CssDeclaration("display", List.of("block")),
                            new CssDeclaration("margin-bottom", List.of("10px"))
                    )
            )
    ));
}
