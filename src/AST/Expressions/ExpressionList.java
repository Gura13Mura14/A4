package AST.Expressions;

import AST.ASTNode;
import AST.ListStructure;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ExpressionList implements Expression {
    private ASTNode expression;
    private ListStructure list;

    public ExpressionList(ASTNode expression, ListStructure list) {
        this.expression = expression;
        this.list = list;
    }

    public ASTNode getExpression() { return expression; }
    public ListStructure getList() { return list; }

    @Override
    public String toString() {
        return "\nExpressionList{" + expression + " " + list + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String exprJs = (expression != null) ? expression.generate(ctx).js : "";
        String listJs = (list != null) ? list.generate(ctx).js : "";
        if (!listJs.isEmpty()) {
            return new GenChunk("", exprJs + listJs, "");
        }
        return new GenChunk("", exprJs, "");
    }

}
