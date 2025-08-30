package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ReturnExp implements Expression {
    public ASTNode returnStatement;

    public ReturnExp(ASTNode returnStatement) {
        this.returnStatement = returnStatement;
    }

    @Override
    public String toString() {
        return "ReturnExp{\n" + returnStatement + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        GenChunk inner = returnStatement != null ? returnStatement.generate(ctx) : GenChunk.empty();
        // نرجّع "return expr" بدون ; — الستيتمنت المشتقة (إن وُجدت) بتضيف الفاصلة.
        return new GenChunk("", "return " + inner.js, "");
    }
}
