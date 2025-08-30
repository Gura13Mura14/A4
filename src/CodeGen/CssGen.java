package CodeGen;

import AST.ASTNode;
import AST.css.CssDeclaration;
import AST.css.CssRule;
import AST.css.Stylesheet;

import java.util.List;

public class CssGen {

    private final StringBuilder output = new StringBuilder();
    private int indentLevel = 0;

    private String indent() {
        return "  ".repeat(indentLevel);
    }

    public String generate(ASTNode node) {
        if (node instanceof Stylesheet) {
            visitStylesheet((Stylesheet) node);
        }
        return output.toString();
    }

    private void visitStylesheet(Stylesheet sheet) {
        for (CssRule rule : sheet.rules) {
            visitCssRule(rule);
        }
    }

    private void visitCssRule(CssRule rule) {
        for (List<String> selectorParts : rule.selectors) {
            // نركب السطر النهائي من أجزاء selector
            StringBuilder selBuilder = new StringBuilder();
            boolean firstPart = true;
            for (String part : selectorParts) {
                if (!firstPart) selBuilder.append(" ");
                firstPart = false;

                if (part.startsWith("class:")) {
                    // نص الـ token من ANTLR عادة يحتوي على النقطة '.' فعلى سبيل المثال ".product-detail"
                    selBuilder.append(part.substring("class:".length()));
                } else if (part.startsWith("id:")) {
                    selBuilder.append(part.substring("id:".length()));
                } else if (part.startsWith("element:")) {
                    selBuilder.append(part.substring("element:".length()));
                } else if (part.startsWith("pseudo:")) {
                    selBuilder.append(":").append(part.substring("pseudo:".length()));
                } else {
                    selBuilder.append(part);
                }
            }

            String selectorStr = selBuilder.toString().trim();
            if (selectorStr.isEmpty()) continue; // سلامة

            output.append(selectorStr).append(" {\n");
            indentLevel++;
            for (CssDeclaration decl : rule.declarations) {
                visitCssDeclaration(decl);
            }
            indentLevel--;
            output.append("}\n\n");
        }
    }

    private void visitCssDeclaration(CssDeclaration decl) {
        output.append(indent())
                .append(decl.property)
                .append(": ")
                .append(String.join(" ", decl.values))
                .append(";\n");
    }
}