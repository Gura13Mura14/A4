package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Operator implements ASTNode {
    private String operator;
    public Operator(String operator){ this.operator = operator; }
    public String getOperator(){ return operator; }
    @Override public String toString(){ return "\nOperator{" + operator + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        return new GenChunk("", operator, "");
    }
}
