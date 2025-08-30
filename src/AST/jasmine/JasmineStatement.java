package AST.jasmine;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public abstract class JasmineStatement implements ASTNode {
    public abstract String toGrammarString(int indent);

    // now returns GenChunk to match ASTNode.generate
    public abstract GenChunk generate(GenCtx ctx);
}
