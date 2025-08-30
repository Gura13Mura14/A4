package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.List;

public class ShortIf implements ASTNode {
    private ASTNode expression;
    private Statement statement;
    private List<ShortElseIf> shortElseIfs = new java.util.ArrayList<>();
    private ShortElse shortElse;

    public ShortIf(ASTNode expression, Statement statement) {
        this.expression = expression;
        this.statement = statement;
    }

    public void addShortElseIf(ShortElseIf s) { this.shortElseIfs.add(s); }
    public void setShortElse(ShortElse s) { this.shortElse = s; }
    public ASTNode getExpression() { return expression; }
    public Statement getStatement() { return statement; }

    @Override
    public String toString() { return "\nShortIf{" + expression + statement + shortElseIfs + shortElse + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String cond;
        if (expression instanceof ASTNode) cond = ((ASTNode) expression).generate(ctx).js;
        else cond = expression == null ? "false" : expression.toString();
        if (cond == null || cond.isBlank()) cond = expression.toString();

        GenChunk mainBody = (statement != null) ? statement.generate(ctx) : GenChunk.empty();
        StringBuilder out = new StringBuilder();
        out.append("if (").append(cond).append(") ").append(JsEmit.ensureBlock(mainBody.js)).append("\n");

        for (ShortElseIf elif : shortElseIfs) {
            GenChunk g = elif.generate(ctx);
            out.append(g.js);
        }
        if (shortElse != null) {
            GenChunk ge = shortElse.generate(ctx);
            out.append(ge.js);
        }
        return new GenChunk("", out.toString(), "");
    }
}
