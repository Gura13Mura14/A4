package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class ElseIfStatement implements ASTNode {
    private ASTNode condition;
    private Block block;

    public ElseIfStatement(ASTNode condition, Block block) {
        this.condition = condition;
        this.block = block;
    }

    public ASTNode getCondition() { return condition; }
    public Block getBlock() { return block; }

    @Override
    public String toString() {
        return "\nElseIfStatement{" + condition + block + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String cond;
        if (condition instanceof ASTNode) {
            ASTNode n = (ASTNode) condition;
            cond = CodeFor.expr(n, ctx);
        } else {
            cond = (condition != null ? condition.toString() : "false /*TODO*/");
        }

        GenChunk b = (block != null) ? block.generate(ctx) : GenChunk.empty();
        String js = "else if (" + cond + ") " + JsEmit.ensureBlock(b.js) + "\n";
        return new GenChunk("", js, "");
    }

    // مساعد صغير لقراءة تعبير كسطر واحد
    static class CodeFor {
        static String expr(ASTNode n, GenCtx ctx) {
            GenChunk g = n.generate(ctx);
            return CodeGen.JsEmit.removeTrailingSemicolon(g.js);
        }
    }
}
