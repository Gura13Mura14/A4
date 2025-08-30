package AST;

import AST.Expressions.Expression;
import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class ShortElseIf implements ASTNode {
    private Expression expression;
    private Statement statement;

    public ShortElseIf(Expression expression, Statement statement) {
        this.expression = expression;
        this.statement = statement;
    }

    public Expression getExpression() { return expression; }
    public Statement getStatement() { return statement; }

    @Override
    public String toString() { return "\nShortElseIf{expression=" + expression + ", statement=" + statement + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String cond = (expression instanceof ASTNode) ? ((ASTNode) expression).generate(ctx).js : expression.toString();
        if (cond == null || cond.isBlank()) cond = expression.toString();
        GenChunk body = (statement != null) ? statement.generate(ctx) : GenChunk.empty();
        String js = "else if (" + cond + ") " + JsEmit.ensureBlock(body.js) + "\n";
        return new GenChunk("", js, "");
    }
}
