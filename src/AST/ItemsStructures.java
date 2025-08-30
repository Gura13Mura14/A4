package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ItemsStructures implements ASTNode {
    private Object structure;

    public ItemsStructures(Object structure) { this.structure = structure; }
    public Object getStructure() { return structure; }

    @Override public String toString() { return "\nItemsStructure{" + structure + '}'; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        if (structure instanceof ASTNode n) {
            return n.generate(ctx);
        }
        if (structure instanceof String s) {
            return new GenChunk("", "\"" + s.replace("\"","\\\"") + "\"", "");
        }
        if (structure instanceof Number || structure instanceof Boolean) {
            return new GenChunk("", structure.toString(), "");
        }
        if (structure == null) return new GenChunk("", "null", "");
        return new GenChunk("", "/*TODO item*/", "");
    }
}
