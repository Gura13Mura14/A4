package AST.Expressions;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class PostDecrementExpression implements Expression {
    public String identifier;

    public PostDecrementExpression(String identifier) {
        this.identifier = identifier;
    }

    @Override
    public String toString() {
        return "PostDecrementExpression{" + identifier + "--" + "}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        return new GenChunk("", identifier + "--", "");
    }
}
