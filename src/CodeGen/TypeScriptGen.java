package CodeGen;

import AST.ASTNode;
import java.util.List;

public class TypeScriptGen {

    public GenChunk generate(List<ASTNode> nodes, GenCtx ctx) {
        StringBuilder html = new StringBuilder();
        StringBuilder css  = new StringBuilder();
        StringBuilder imports = new StringBuilder();
        StringBuilder body = new StringBuilder();

        for (ASTNode n : nodes) {
            if (n == null) continue;
            GenChunk g = n.generate(ctx);
            if (g.html != null) html.append(g.html);
            if (g.css  != null) css.append(g.css);

            String js = g.js == null ? "" : g.js;
            if (js.contains("/*__IMPORT__*/")) {
                imports.append(js.replace("/*__IMPORT__*/", ""));
                if (!js.trim().endsWith(";")) imports.append(";");
                imports.append("\n");
            } else {
                body.append(js);
                if (!js.endsWith("\n")) body.append("\n");
            }
        }

        String outJs =
                imports.toString() +
                        "\n" +
                        "(function(){\n" +
                        JsEmit.indent(body.toString(), 2) +
                        "})();\n";

        return new GenChunk(html.toString(), outJs, css.toString());
    }
}
