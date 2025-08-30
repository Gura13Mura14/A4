package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ONEOR implements Expression {
    private ASTNode left;
    private ASTNode right;

    public ONEOR(ASTNode left, ASTNode right) {
        this.left = left;
        this.right = right;
    }

    public ASTNode getLeft() { return left; }
    public ASTNode getRight() { return right; }

    @Override
    public String toString() {
        return "OneOr{left=" + left + ", right=" + right + '}';
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // غير واضح إن كانت Union Type (|) أم منطقية ||.
        // نستخدم OR منطقي كافتراضي آمن للتنفيذ runtime.
        GenChunk l = left != null ? left.generate(ctx) : GenChunk.empty();
        GenChunk r = right != null ? right.generate(ctx) : GenChunk.empty();
        return new GenChunk("", l.js + " || " + r.js, "");
    }
}
