package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class ReturnStatement implements ASTNode {
    private ASTNode expression;

    public ReturnStatement(ASTNode expression) { this.expression = expression; }
    public ASTNode getExpression() { return expression; }
    public void setExpression(ASTNode expression) { this.expression = expression; }

    @Override
    public String toString() {
        return "ReturnStatement{" + "expression=" + (expression != null ? expression : "void") + '}';
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        if (expression == null) return new GenChunk("", "return;", "");
        GenChunk c = (expression instanceof ASTNode) ? ((ASTNode) expression).generate(ctx) : GenChunk.empty();
        String exprJs = (c != null && c.js != null && !c.js.isBlank())
                ? JsEmit.removeTrailingSemicolon(c.js)
                : expression.toString();
        return new GenChunk("", "return " + exprJs + ";", "");
    }
}
