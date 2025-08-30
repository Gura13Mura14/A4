package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class ElseStatement implements ASTNode {
    private Block block;

    public ElseStatement(Block block) { this.block = block; }
    public Block getBlock() { return block; }

    @Override public String toString() { return "\nElseStatement{" + block + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        GenChunk b = (block != null) ? block.generate(ctx) : GenChunk.empty();
        String js = "else " + JsEmit.ensureBlock(b.js) + "\n";
        return new GenChunk("", js, "");
    }
}
