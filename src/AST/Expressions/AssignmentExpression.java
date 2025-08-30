package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class AssignmentExpression implements Expression {
    private ASTNode left;
    private ASTNode right;

    public AssignmentExpression(ASTNode left, ASTNode right) {
        this.left = left;
        this.right = right;
    }

    public ASTNode getLeft() { return left; }
    public ASTNode getRight() { return right; }

    @Override
    public String toString() {
        return "\nAssignmentExpression{" + left + " = " + right + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String leftJs  = (left  != null) ? left.generate(ctx).js : "/* missing LHS */";
        String rightJs = (right != null) ? right.generate(ctx).js : "/* missing RHS */";
        return new GenChunk("", leftJs + " = " + rightJs, "");
    }

}
