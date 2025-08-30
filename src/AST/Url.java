package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class Url implements ASTNode {
    private final String value;
    private final boolean isStyleUrl;
    private final String prefix;

    public Url(String prefix, String value, boolean isStyleUrl) {
        this.prefix = prefix;
        this.value = value;
        this.isStyleUrl = isStyleUrl;
    }
    public Url(String replace) { this.value = replace; this.isStyleUrl = false; this.prefix = ""; }
    public Url(String replace, String value, boolean isStyleUrl, String prefix) { this.value = value; this.isStyleUrl = isStyleUrl; this.prefix = prefix; }

    public String getValue() { return value; }
    public boolean isStyleUrl() { return isStyleUrl; }
    public String getPrefix() { return prefix; }

    @Override
    public String toString() { return "Url{prefix='" + prefix + "', value='" + value + "', isStyleUrl=" + isStyleUrl + "}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // نعيد قيمة مقنّنة للـ JS (quoted string)
        String v = value == null ? "" : value;
        return new GenChunk("", JsEmit.quoteIfNeeded(v), "");
    }
}
