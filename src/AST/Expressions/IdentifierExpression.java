package AST.Expressions;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class IdentifierExpression implements Expression {
    private String name;

    public IdentifierExpression(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "\nIdentifierExpression{" + name + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        return new GenChunk("", name, "");
    }
}
