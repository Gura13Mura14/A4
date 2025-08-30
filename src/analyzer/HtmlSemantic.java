package analyzer;

import AST.html.HtmlAttribute;
import symbol.HtmlSymbol;
import symbol.SemanticSymbol;

import java.util.ArrayList;
import java.util.List;

public class HtmlSemantic {

    public List<SemanticSymbol> analyze(String tagName, List<HtmlAttribute> attributes, int line, int column) {
        List<SemanticSymbol> symbols = new ArrayList<>();

        if (!"img".equals(tagName)) return symbols;

        for (HtmlAttribute attr : attributes) {
            String name = attr.name;
            String value = attr.value;

            String errorType = null;
            String type = "PropertyBinding";

            if (name.startsWith("[") && name.endsWith("]")) {
                String propName = name.substring(1, name.length() - 1);
                if (!HtmlSymbol.isValidProperty(tagName, propName)) {
                    errorType = "InvalidHtmlProperty";
                }
                symbols.add(new SemanticSymbol(propName, type, value, line, column, errorType));
            } else {
                // خصائص عادية نعتبرها صحيحة
                symbols.add(new SemanticSymbol(name, "HtmlAttribute", value, line, column, null));
            }
        }

        return symbols;
    }
}
