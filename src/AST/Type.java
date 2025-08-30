package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Type implements ASTNode {
    private String type;
    public Type(String type) { this.type = type; }
    public String getType() { return type; }

    @Override
    public String toString() { return "\nType{" + type + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // Type في TS — في JS نرجّع keyword إذا مناسب، خلاف ذلك فارغ
        if (type == null) return GenChunk.empty();
        String t = type.trim().toLowerCase();
        if ("const".equals(t) || "let".equals(t) || "var".equals(t)) return new GenChunk("", t, "");
        return GenChunk.empty();
    }
}
