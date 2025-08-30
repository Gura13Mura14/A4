package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Await implements Expression {
    private ASTNode expr;

    public Await(ASTNode expr) { this.expr = expr; }
    public ASTNode getExpr() { return expr; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String inner = (expr != null) ? expr.generate(ctx).js : "/* missing expr */";
        return new GenChunk("", "await " + inner, "");
    }
}
