package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Literal implements ASTNode {
    private Object value;
    private String type;

    public Literal(Object value, String type) { this.value = value; this.type = type; }
    public Object getValue() { return value; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return "\nLiteral{" + "value=" + value + ", type='" + type + '\'' + '}';
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String js = toJs(value, type);
        return new GenChunk("", js, "");
    }

    private static String toJs(Object v, String t) {
        if (v == null) return "null";
        String type = (t == null) ? "" : t.toLowerCase();

        // لو v نفسه ASTNode (مثل DataStructure/ListStructure) ولّده
        if (v instanceof ASTNode n) return n.generate(new CodeGen.GenCtx()).js;

        switch (type) {
            case "string":
                return "\"" + v.toString().replace("\\", "\\\\").replace("\"","\\\"").replace("\n","\\n") + "\"";
            case "number":
            case "boolean":
                return v.toString();
            case "null":
                return "null";
            case "array":
                if (v instanceof List<?> list) {
                    String items = list.stream()
                            .map(x -> (x instanceof ASTNode n) ? n.generate(new CodeGen.GenCtx()).js
                                    : (x instanceof String s) ? "\"" + s.replace("\"","\\\"") + "\""
                                    : String.valueOf(x))
                            .collect(Collectors.joining(", "));
                    return "[" + items + "]";
                }
                break;
            case "object":
                if (v instanceof Map<?,?> map) {
                    String entries = map.entrySet().stream()
                            .map(e -> "\"" + e.getKey() + "\": " + toJs(e.getValue(), null))
                            .collect(Collectors.joining(", "));
                    return "{ " + entries + " }";
                }
                break;
        }
        // fallback ذكي
        if (v instanceof String s) return "\"" + s.replace("\"","\\\"") + "\"";
        return String.valueOf(v);
    }
}
