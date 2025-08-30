package AST.css;

import java.util.List;

public class ProductDetailASTCss {
        public static final Stylesheet css = new Stylesheet(List.of(
                // ==== .product-detail ====
                new CssRule(
                        List.of(List.of("class:product-detail")),
                        List.of(
                                new CssDeclaration("background-color", List.of("#fff")),
                                new CssDeclaration("border", List.of("1px solid #ddd")),
                                new CssDeclaration("padding", List.of("15px")),
                                new CssDeclaration("max-width", List.of("300px")),
                                new CssDeclaration("border-radius", List.of("8px"))
                        )
                ),
                // ==== .product-detail img ====
                new CssRule(
                        List.of(List.of("class:product-detail", "element:img")),
                        List.of(
                                new CssDeclaration("width", List.of("150px")),
                                new CssDeclaration("height", List.of("150px")),
                                new CssDeclaration("display", List.of("block")),
                                new CssDeclaration("margin-bottom", List.of("10px")),
                                new CssDeclaration("object-fit", List.of("cover"))
                        )
                ),
                // ==== .product-detail h2 ====
                new CssRule(
                        List.of(List.of("class:product-detail", "element:h2")),
                        List.of(
                                new CssDeclaration("margin", List.of("10px", "0")),
                                new CssDeclaration("color", List.of("#2c3e50"))
                        )
                ),
                // ==== .product-detail p ====
                new CssRule(
                        List.of(List.of("class:product-detail", "element:p")),
                        List.of(
                                new CssDeclaration("font-size", List.of("14px")),
                                new CssDeclaration("color", List.of("#555"))
                        )
                ),
                // ==== .btn ====
                new CssRule(
                        List.of(List.of("class:btn")),
                        List.of(
                                new CssDeclaration("padding", List.of("8px", "12px")),
                                new CssDeclaration("border", List.of("none")),
                                new CssDeclaration("border-radius", List.of("6px")),
                                new CssDeclaration("cursor", List.of("pointer")),
                                new CssDeclaration("margin-right", List.of("5px"))
                        )
                ),
                // ==== .btn.delete ====
                new CssRule(
                        List.of(List.of("class:btn.delete")),
                        List.of(
                                new CssDeclaration("background-color", List.of("#e74c3c")),
                                new CssDeclaration("color", List.of("#fff"))
                        )
                ),
                // ==== .btn.edit ====
                new CssRule(
                        List.of(List.of("class:btn.edit")),
                        List.of(
                                new CssDeclaration("background-color", List.of("#3498db")),
                                new CssDeclaration("color", List.of("#fff"))
                        )
                )
        ));
}
