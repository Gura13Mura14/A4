package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class TypeAssertionExpression implements Expression {
    private ASTNode expression;
    private String typeIdentifier;

    public TypeAssertionExpression(ASTNode expression, String typeIdentifier) {
        this.expression = expression;
        this.typeIdentifier = typeIdentifier;
    }

    public ASTNode getExpression() { return expression; }
    public String getTypeIdentifier() { return typeIdentifier; }

    @Override
    public String toString() {
        return "\nTypeAssertionExpression{" + expression + ", typeIdentifier='" + typeIdentifier + "'\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // assertions تُزال في JS
        return expression != null ? expression.generate(ctx) : GenChunk.empty();
    }
}
