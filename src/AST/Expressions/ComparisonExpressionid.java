package AST.Expressions;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ComparisonExpressionid implements Expression {
    private String operator;
    private String identifier;

    public ComparisonExpressionid(String operator, String identifier) {
        this.operator = operator;
        this.identifier = identifier;
    }

    public String getOperator() { return operator; }
    public String getIdentifier() { return identifier; }

    @Override
    public String toString() {
        return "ComparisonExpressionId{" +
                "operator='" + operator + '\'' +
                ", identifier='" + identifier + '\'' +
                '}';
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // مثال: "instanceof Foo" أو "in obj"
        return new GenChunk("", operator + " " + identifier, "");
    }
}
