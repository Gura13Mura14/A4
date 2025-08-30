package AST.Expressions;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class GenericTypeExpression implements Expression {
    private ASTNode expression;
    private String typeIdentifier;

    public GenericTypeExpression(ASTNode expression, String typeIdentifier) {
        this.expression = expression;
        this.typeIdentifier = typeIdentifier;
    }

    public ASTNode getExpression() { return expression; }
    public String getTypeIdentifier() { return typeIdentifier; }

    @Override
    public String toString() {
        return "\nGenericTypeExpression{" + expression + ", typeIdentifier='" + typeIdentifier + "'\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // Generics تُزال في JS
        return expression != null ? expression.generate(ctx) : GenChunk.empty();
    }
}
