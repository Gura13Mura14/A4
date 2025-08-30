package CodeGen;

public class JsEmit {

    public static String indent(String s, int spaces) {
        if (s == null || s.isEmpty()) return "";
        String pad = " ".repeat(spaces);
        return s.replaceAll("(?m)^", pad);
    }

    public static String ensureBlock(String bodyJs) {
        String t = bodyJs == null ? "" : bodyJs.trim();
        if (t.isEmpty()) return "{ }";
        if (t.startsWith("{")) return t;
        return "{\n" + indent(bodyJs, 2) + "\n}";
    }

    public static String removeTrailingSemicolon(String s) {
        if (s == null) return "";
        String t = s.trim();
        if (t.endsWith(";")) t = t.substring(0, t.length()-1);
        return t;
    }

    public static String line(String s) {
        if (s == null || s.isBlank()) return "";
        String t = s.trim();
        if (!t.endsWith(";")) t += ";";
        return t;
    }

    public static boolean isQuoted(String s) {
        if (s == null) return false;
        String t = s.trim();
        return (t.startsWith("\"") && t.endsWith("\"")) || (t.startsWith("'") && t.endsWith("'"));
    }

    public static boolean isIdentifier(String s) {
        if (s == null) return false;
        return s.matches("[A-Za-z_$][A-Za-z0-9_$]*");
    }

    public static String quoteIfNeeded(String s) {
        if (s == null) return "\"\"";
        String t = s.trim();
        if (isQuoted(t) || isIdentifier(t)) return t;
        return "\"" + t.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }

    public static String join(java.util.List<String> items) {
        return String.join(", ", items);
    }
}
