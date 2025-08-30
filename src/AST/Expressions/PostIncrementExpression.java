package AST.Expressions;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class PostIncrementExpression implements Expression {
    public String identifier;

    public PostIncrementExpression(String identifier) {
        this.identifier = identifier;
    }

    @Override
    public String toString() {
        return "PostIncrementExpression{" + identifier + "++" + "}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        return new GenChunk("", identifier + "++", "");
    }
}
