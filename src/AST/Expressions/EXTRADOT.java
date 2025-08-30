package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class EXTRADOT implements Expression {
    private ASTNode expression;

    public EXTRADOT(ASTNode expression) {
        this.expression = expression;
    }

    public ASTNode getExpression() { return expression; }

    @Override
    public String toString() {
        return "ExtraDot{... " + expression + "}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        GenChunk inner = expression != null ? expression.generate(ctx) : GenChunk.empty();
        // spread: يستخدم داخل array/object/call — نعيده كنص خام
        return new GenChunk("", "..." + inner.js, "");
    }
}
