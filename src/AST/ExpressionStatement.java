package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class ExpressionStatement implements ASTNode {
    private ASTNode expression;

    public ExpressionStatement(ASTNode expression) {
        this.expression = expression;
    }

    public ASTNode getExpression() {
        return expression;
    }

    public void setExpression(ASTNode expression) {
        this.expression = expression;
    }

    @Override
    public String toString() {
        return "\nExpressionStatement{" + expression + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        if (expression instanceof ASTNode) {
            ASTNode node = (ASTNode) expression;
            GenChunk g = node.generate(ctx);
            String line = JsEmit.line(JsEmit.removeTrailingSemicolon(g.js));
            return new GenChunk("", line + "\n", "");
        }
        return new GenChunk("", "// TODO expr-stmt\n", "");
    }
}
