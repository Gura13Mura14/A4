package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class DataStructure implements ASTNode {
    private ASTNode structure;

    public DataStructure(ASTNode structure) {
        this.structure = structure;
    }

    public ASTNode getStructure() {
        return structure;
    }

    @Override
    public String toString() {
        return "\nDataStructure{" + structure + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        if (structure instanceof ASTNode) {
            ASTNode node = (ASTNode) structure;
            return node.generate(ctx);
        }
        return new GenChunk("", "/* TODO: unknown data-structure */", "");
    }
}
