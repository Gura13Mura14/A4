package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

import java.util.List;

public class ScriptBlock implements ASTNode {
    private final List<ASTNode> statements = new java.util.ArrayList<>();

    public void addStatement(ASTNode statement) { if (statement != null) statements.add(statement); }
    public List<ASTNode> getStatements() { return statements; }

    @Override
    public String toString() { return "ScriptBlock{" + statements + "}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        GenChunk acc = GenChunk.empty();
        for (ASTNode s : statements) {
            if (s == null) continue;
            acc = acc.plus(s.generate(ctx));
        }
        return acc;
    }
}
