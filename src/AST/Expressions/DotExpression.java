package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class DotExpression implements Expression {
    private ASTNode left;
    private ASTNode right;

    public DotExpression(ASTNode left, ASTNode right) {
        this.left = left;
        this.right = right;
    }

    public ASTNode getLeft() { return left; }
    public ASTNode getRight() { return right; }

    @Override
    public String toString() {
        return "\nDotExpression{" + left + "." + right + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        GenChunk l = left.generate(ctx);
        GenChunk r = right.generate(ctx);
        return new GenChunk("", l.js + "." + r.js, "");
    }
}
