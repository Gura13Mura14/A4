package AST.Expressions;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ThisExpression implements Expression {
    @Override
    public String toString() {
        return "ThisExpression";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        return new GenChunk("", "this", "");
    }
}
