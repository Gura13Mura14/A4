package symbol;

import AST.css.CssDeclaration;
import AST.css.CssRule;
import AST.css.Stylesheet;

import java.util.List;

public class CssSymbolTable {

    public CssSymbol build(Stylesheet stylesheet) {
        CssSymbol symbolTable = new CssSymbol();

        for (CssRule rule : stylesheet.rules) {

            // الآن كل selectorParts عبارة عن List<String>
            for (List<String> selectorParts : rule.selectors) {

                // نعيد بناء السلكتور كسطر CSS صالح
                String selectorStr = buildSelectorString(selectorParts);

                // أضف الخصائص إلى جدول الرموز
                for (CssDeclaration declaration : rule.declarations) {
                    String property = declaration.property;
                    String value = String.join(" ", declaration.values);
                    symbolTable.add(selectorStr, property, value);
                }
            }
        }

        return symbolTable;
    }

    // دالة مساعدة لتحويل أجزاء السلكتور إلى نص CSS صحيح
    private String buildSelectorString(List<String> parts) {
        StringBuilder sb = new StringBuilder();
        boolean firstPart = true;

        for (String part : parts) {
            if (!firstPart) sb.append(" ");
            firstPart = false;

            if (part.startsWith("class:")) {
                sb.append(part.substring("class:".length())); // يحتوي النقطة من قبل ANTLR
            } else if (part.startsWith("id:")) {
                sb.append(part.substring("id:".length())); // يحتوي #
            } else if (part.startsWith("element:")) {
                sb.append(part.substring("element:".length()));
            } else if (part.startsWith("pseudo:")) {
                sb.append(":").append(part.substring("pseudo:".length()));
            } else {
                sb.append(part);
            }
        }

        return sb.toString().trim();
    }
}
