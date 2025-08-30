package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Standalone implements ASTNode {
    private boolean value;
    public Standalone(boolean value) { this.value = value; }
    public boolean getValue() { return value; }

    @Override
    public String toString() { return "\nStandalone{" + value + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // إرجاع قيمة بوليانية كـ JS literal
        return new GenChunk("", value ? "true" : "false", "");
    }
}
