package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ComponentDeclaration implements ASTNode {
    private Selector selector;
    private Standalone standalone;
    private Imports imports;
    private Url templateUrl;
    private Url styleUrl;
    private Template template;

    // الجديد ↓↓↓
    private String className;
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public Selector getSelector() { return selector; }
    public void setSelector(Selector selector) { this.selector = selector; }
    public Standalone getStandalone() { return standalone; }
    public void setStandalone(Standalone standalone) { this.standalone = standalone; }
    public Imports getImports() { return imports; }
    public void setImports(Imports imports) { this.imports = imports; }
    public Url getTemplateUrl() { return templateUrl; }
    public void setTemplateUrl(Url templateUrl) { this.templateUrl = templateUrl; }
    public Url getStyleUrl() { return styleUrl; }
    public void setStyleUrl(Url styleUrl) { this.styleUrl = styleUrl; }
    public Template getTemplate() { return template; }
    public void setTemplate(Template template) { this.template = template; }

    @Override
    public String toString() {
        return "\nComponentDeclaration{" +
                ((selector!=null)?"\n" +selector:"") +
                ((standalone!=null)?",\n" +standalone:"") +
                ((imports!=null)? ",\n" +imports:"") +
                ((templateUrl!=null)? ",\n" + templateUrl:"") +
                ((styleUrl!=null)? ",\n" +styleUrl:"") +
                ((template!=null)?",\n" +template:"") +
                ((className!=null)?",\nclassName=" +className:"") +
                "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // نجمع القيم
        String sel  = selector   != null ? selector.toString()   : null;
        String tmpl = template   != null ? template.toString()   : null;
        String tUrl = templateUrl!= null ? templateUrl.toString(): null;
        String sUrl = styleUrl   != null ? styleUrl.toString()   : null;
        String imp  = imports    != null ? imports.toString()    : null;
        String stand= standalone != null ? standalone.toString() : null;

        StringBuilder js = new StringBuilder();
        js.append("window.__ng = window.__ng || { components: [] };\n");
        js.append("window.__ng.components.push({\n");
        if (sel  != null) js.append("  selector: ").append(quote(sel)).append(",\n");
        if (stand!= null) js.append("  standalone: ").append(stand).append(",\n");
        if (imp  != null) js.append("  imports: ").append(quote(imp)).append(",\n");
        if (tmpl != null) js.append("  template: ").append(quote(tmpl)).append(",\n");
        if (tUrl != null) js.append("  templateUrl: ").append(quote(tUrl)).append(",\n");
        if (sUrl != null) js.append("  styleUrl: ").append(quote(sUrl)).append(",\n");
        if (className != null) js.append("  class: ").append(className).append(",\n"); // الجديد
        js.append("});\n");

        return new GenChunk("", js.toString(), "");
    }

    private static String quote(String s) {
        if (s == null) return "null";
        String t = s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
        return "\"" + t + "\"";
    }
}
