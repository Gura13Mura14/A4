package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ExistingExpression implements Expression {
    public ASTNode expression;

    public ExistingExpression(ASTNode expression) {
        this.expression = expression;
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        return expression != null ? expression.generate(ctx) : GenChunk.empty();
    }
}
