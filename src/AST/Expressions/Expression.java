package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public interface Expression extends ASTNode {
    @Override
    GenChunk generate(GenCtx ctx);
}
