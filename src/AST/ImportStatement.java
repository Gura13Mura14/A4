package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ImportStatement implements ASTNode {
    private String source;
    private String defaultImport;
    private ImportSpecifier.Specifier wildcardImport;
    private List<ImportSpecifier> namedImports;

    public ImportStatement() { this.namedImports = new ArrayList<>(); }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getDefaultImport() { return defaultImport; }
    public void setDefaultImport(String defaultImport) { this.defaultImport = defaultImport; }
    public ImportSpecifier.Specifier getWildcardImport() { return wildcardImport; }
    public void setWildcardImport(ImportSpecifier.Specifier wildcardImport) { this.wildcardImport = wildcardImport; }
    public List<ImportSpecifier> getNamedImports() { return namedImports; }
    public void addNamedImport(ImportSpecifier namedImport) { this.namedImports.add(namedImport); }

    @Override
    public String toString() {
        return "\nImportStatement{" +
                "source='" + source + '\'' +
                (defaultImport != null ?  defaultImport + '\'' : "") +
                (wildcardImport != null ?  wildcardImport : "") +
                (!namedImports.isEmpty() ?  namedImports : "") +
                '}';
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        if (source == null) return new GenChunk("", "/*__IMPORT__*/ /* invalid import: missing source */", "");

        StringBuilder left = new StringBuilder();

        if (defaultImport != null && !defaultImport.isBlank()) {
            left.append(defaultImport.trim());
        }

        if (wildcardImport != null) {
            if (left.length() > 0) left.append(", ");
            // نتوقع alias في wildcard (import * as Alias from '...')
            String alias = wildcardImport.getAlias() != null ? wildcardImport.getAlias() : wildcardImport.getName();
            left.append("* as ").append(alias);
        }

        if (namedImports != null && !namedImports.isEmpty()) {
            String named = namedImports.stream()
                    .flatMap(n -> n.getSpecifiers().stream())
                    .map(s -> s.getAlias() == null ? s.getName() : (s.getName() + " as " + s.getAlias()))
                    .collect(Collectors.joining(", "));
            if (left.length() > 0) left.append(", ");
            left.append("{ ").append(named).append(" }");  // ✅ قوس واحد فقط
        }


        String src = source;
        // تأمين علامات اقتباس
        if (!(src.startsWith("\"") || src.startsWith("'"))) src = "\"" + src + "\"";

        String line = "import " + (left.length() == 0 ? "" : left.toString() + " ") + "from " + src + ";";
        // نحط الوسم ليلمّها TypeScriptGen فوق
        return new GenChunk("", "/*__IMPORT__*/ " + line + "\n", "");
    }
}
