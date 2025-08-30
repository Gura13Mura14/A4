package analyzer;

import AST.css.CssRule;
import AST.css.Stylesheet;
import symbol.CssSymbol;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CssSemantic {

    private static final Set<String> VALID_HTML_ELEMENTS = new HashSet<>(Arrays.asList(
            "div", "span", "p", "ul", "li", "img", "a", "input", "form", "button", "section", "article",
            "nav", "header", "footer", "main", "aside", "h1", "h2", "h3", "h4", "h5", "h6"
    ));

    private CssSymbol symbolTable;
    private Set<String> knownComponentTags;
    private Set<String> knownClassNames;
    private Set<String> knownIds;
    private boolean hasError = false;
    public CssSemantic(Set<String> knownComponentTags,
                       Set<String> knownClassNames,
                       Set<String> knownIds,
                       CssSymbol symbolTable) {
        this.knownComponentTags = knownComponentTags;
        this.knownClassNames = knownClassNames;
        this.knownIds = knownIds;
        this.symbolTable = symbolTable;
    }

    public void analyze(Stylesheet stylesheet) {
        for (CssRule rule : stylesheet.rules) {
            for (List<String> selectorParts : rule.selectors) {
                for (String part : selectorParts) {

                    if (part.startsWith("class:")) {
                        // نخزن النص الأصلي بالنقطة
                        String rawClass = part.substring("class:".length()); // فيه النقطة
                        String className = rawClass.startsWith(".") ? rawClass.substring(1) : rawClass; // بدون النقطة للتحقق
                        symbolTable.addClassSelector(className);

                        if (!knownClassNames.contains(className)) {
                            reportSemanticError("Class selector '" + rawClass + "' is not defined in known HTML or component.");
                        }

                    } else if (part.startsWith("id:")) {
                        String rawId = part.substring("id:".length()); // فيه #
                        String idName = rawId.startsWith("#") ? rawId.substring(1) : rawId;
                        symbolTable.addIdSelector(idName);

                        if (!knownIds.contains(idName)) {
                            reportSemanticError("ID selector '" + rawId + "' is not defined in known HTML or component.");
                        }

                    } else if (part.startsWith("element:")) {
                        String elementName = part.substring("element:".length());
                        if (!VALID_HTML_ELEMENTS.contains(elementName) && !knownComponentTags.contains(elementName)) {
                            reportSemanticError("Unknown element selector: '" + elementName + "'");
                        }
                        symbolTable.addElementSelector(elementName);

                    } else if (part.startsWith("pseudo:")) {
                        // pseudo-classes — حالياً ما نتحقق منها
                    }
                }
            }
        }
    }

    private void reportSemanticError(String message) {
        System.err.println("[Semantic Error] " + message);
        hasError = true;
        symbolTable.printSymbolTable(); // يطبع الجدول عند الخطأ
        System.exit(1); // يوقف التنفيذ
    }

    public boolean hasSemanticError() {
        return hasError;
    }
}
