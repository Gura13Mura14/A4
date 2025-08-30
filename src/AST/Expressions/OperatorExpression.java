package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class OperatorExpression implements Expression {
    private ASTNode left;
    private String operator;
    private ASTNode right;

    public OperatorExpression(ASTNode left, String operator, ASTNode right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    public ASTNode getLeft() { return left; }
    public String getOperator() { return operator; }
    public ASTNode getRight() { return right; }

    @Override
    public String toString() {
        return "\nOperatorExpression{" + left + " " + operator + " " + right + "}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        GenChunk l = left.generate(ctx);
        GenChunk r = right.generate(ctx);
        return new GenChunk("", l.js + " " + operator + " " + r.js, "");
    }
}
