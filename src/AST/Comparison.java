package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Comparison implements ASTNode {
    private String comparison;

    public Comparison(String comparison) { this.comparison = comparison; }
    public String getComparison() { return comparison; }

    @Override
    public String toString() {
        return "\nComparison{" + comparison + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // مقارنة بسيطة كـ JS expression
        return new GenChunk("", comparison, "");
    }
}
