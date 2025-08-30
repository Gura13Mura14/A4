package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public interface ASTNode {
    default String toGrammarString(String indent) { return this.toString(); }
    default GenChunk generate(GenCtx ctx) { return GenChunk.empty(); }
    default String toGrammarString(int indent) {
        return this.toString();
    }
}
