package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;
import java.util.ArrayList;
import java.util.List;

public class Block implements ASTNode {
    private List<Statement> statements = new ArrayList<>();
    private ReturnStatement returnStatement;

    public Block() {}

    public void addStatement(Statement statement) {
        this.statements.add(statement);
    }

    public List<Statement> getStatements() { return statements; }
    public ReturnStatement getReturnStatement() { return returnStatement; }
    public void setReturnStatement(ReturnStatement returnStatement) { this.returnStatement = returnStatement; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nBlock {\n");
        if (statements != null) {
            for (Statement stmt : statements) {
                sb.append("  ").append(stmt).append("\n");
            }
        }
        if (returnStatement != null) {
            sb.append("  ").append(returnStatement).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        StringBuilder js = new StringBuilder();
        if (statements != null) {
            for (Statement s : statements) {
                if (s == null) continue;
                js.append(s.generate(ctx).js);
                if (!js.toString().endsWith("\n")) js.append("\n");
            }
        }
        if (returnStatement != null) {
            js.append(returnStatement.generate(ctx).js);
            if (!js.toString().endsWith("\n")) js.append("\n");
        }
        return new GenChunk("", js.toString(), "");
    }
}