package AST;

import AST.Expressions.Expression;
import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class ArrowIf implements ASTNode {
    private Expression condition;  // TODO: Expression.generate(ctx) لسا بده يوصّل
    private ASTNode result;        // ممكن يكون Expression أو Block

    public ArrowIf(Expression condition, ASTNode result) {
        this.condition = condition;
        this.result = result;
    }

    public Expression getCondition() { return condition; }
    public ASTNode getResult() { return result; }

    @Override
    public String toString() {
        return "\nArrowIf{" +
                "\n condition=" + condition +
                ",\n result=" + result +
                "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String condJs = (condition != null) ? condition.generate(ctx).js : "false";

        GenChunk body = (result != null) ? result.generate(ctx) : GenChunk.empty();
        String block = JsEmit.ensureBlock(body.js);

        String js = "if (" + condJs + ") " + block + "\n";
        return new GenChunk("", js, "");
    }

}
