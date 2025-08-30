package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class ShortElse implements ASTNode {
    private Statement statement;
    public ShortElse(Statement statement) { this.statement = statement; }
    public Statement getStatement() { return statement; }

    @Override
    public String toString() { return "\nShortElse{statement=" + statement + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        if (statement == null) return GenChunk.empty();
        GenChunk body = statement.generate(ctx);
        // نضع الـ body داخل block إذا لم تكن block
        String js = "else " + JsEmit.ensureBlock(body.js) + "\n";
        return new GenChunk("", js, "");
    }
}
