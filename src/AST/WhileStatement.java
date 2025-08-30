package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class WhileStatement implements ASTNode {
    private ASTNode condition;
    private Block block;

    public WhileStatement(ASTNode condition, Block block) {
        this.condition = condition;
        this.block = block;
    }

    public ASTNode getCondition() { return condition; }
    public Block getBlock() { return block; }

    @Override
    public String toString() {
        return "\nWhileStatement{" + "\ncondition=" + condition + "\nblock=" + block + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String cond = (condition instanceof ASTNode) ? ((ASTNode) condition).generate(ctx).js : (condition == null ? "false" : condition.toString());
        GenChunk body = (block != null) ? block.generate(ctx) : GenChunk.empty();
        String js = "while (" + cond + ") " + JsEmit.ensureBlock(body.js) + "\n";
        return new GenChunk("", js, "");
    }
}
