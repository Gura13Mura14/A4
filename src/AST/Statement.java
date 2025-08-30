package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Statement implements ASTNode {
    private ASTNode statement;

    public Statement(ASTNode statement) { this.statement = statement; }
    public ASTNode getStatement() { return statement; }

    @Override
    public String toString() {
        if (statement == null) return "Statement{null}";
        return "Statement{" + statement.toString() + "}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        if (statement == null) return GenChunk.empty();
        if (statement instanceof ASTNode) return ((ASTNode) statement).generate(ctx);
        return GenChunk.empty();
    }
}
