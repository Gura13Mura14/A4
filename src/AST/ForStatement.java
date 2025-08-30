package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class ForStatement implements ASTNode {
    private ASTNode initializer, condition, increment;
    private Block block;

    public ForStatement(ASTNode initializer, ASTNode condition, ASTNode increment, Block block) {
        this.initializer = initializer; this.condition = condition;
        this.increment = increment; this.block = block;
    }

    // getters/setters…

    @Override
    public String toString() {
        return "\nForStatement{" + initializer + condition + increment + block + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String init = initPart(initializer, ctx);
        String cond = exprPart(condition, "true");
        String incr = exprPart(increment, "");

        GenChunk b = (block != null) ? block.generate(ctx) : GenChunk.empty();
        String js = "for (" + init + "; " + cond + "; " + incr + ") " + JsEmit.ensureBlock(b.js) + "\n";
        return new GenChunk("", js, "");
    }

    private static String exprPart(ASTNode n, String fallback) {
        if (n == null) return fallback;
        if (n instanceof ASTNode) {
            GenChunk g = ((ASTNode) n).generate(new CodeGen.GenCtx()); // لا نعزل السياق إذا بدك، فيك تمرّر ctx
            return CodeGen.JsEmit.removeTrailingSemicolon(g.js);
        }
        return fallback;
    }

    private static String initPart(ASTNode n, GenCtx ctx) {
        if (n == null) return "";
        GenChunk g = ((ASTNode) n).generate(ctx);
        // داخل for (…) لازم تكون بدون فاصلة منقوطة
        return CodeGen.JsEmit.removeTrailingSemicolon(g.js);
    }
}
