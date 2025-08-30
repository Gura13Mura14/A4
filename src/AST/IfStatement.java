package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.List;
import java.util.ArrayList;

public class IfStatement implements ASTNode {
    private ASTNode condition;
    private Block block;
    private List<ElseIfStatement> elseIfStatements;
    private ElseStatement elseStatement;

    public IfStatement(ASTNode condition, Block block) {
        this.condition = condition;
        this.block = block;
        this.elseIfStatements = new ArrayList<>();
    }

    public void addElseIfStatement(ElseIfStatement e) {
        this.elseIfStatements.add(e);
    }

    public void setElseStatement(ElseStatement e) {
        this.elseStatement = e;
    }

    public ASTNode getCondition() {
        return condition;
    }

    public Block getBlock() {
        return block;
    }

    public List<ElseIfStatement> getElseIfStatements() {
        return elseIfStatements;
    }

    public ElseStatement getElseStatement() {
        return elseStatement;
    }

    @Override
    public String toString() {
        return "\nIfStatement{" + condition + block + elseIfStatements + elseStatement + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String cond;
        if (condition instanceof ASTNode) {
            ASTNode n = (ASTNode) condition;
            cond = CodeGen.JsEmit.removeTrailingSemicolon(n.generate(ctx).js);
        } else {
            cond = (condition != null ? condition.toString() : "false /*TODO*/");
        }

        GenChunk b = (block != null) ? block.generate(ctx) : GenChunk.empty();
        StringBuilder js = new StringBuilder();
        js.append("if (").append(cond).append(") ").append(JsEmit.ensureBlock(b.js)).append("\n");

        if (elseIfStatements != null) {
            for (ElseIfStatement e : elseIfStatements) {
                js.append(e.generate(ctx).js);
            }
        }

        if (elseStatement != null) {
            js.append(elseStatement.generate(ctx).js);
        }

        return new GenChunk("", js.toString(), "");
    }
}
