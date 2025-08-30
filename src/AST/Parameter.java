package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Parameter implements ASTNode {
    private String name;
    public Parameter(String name, Object o){ this.name = name; }
    public String getName(){ return name; }
    @Override public String toString(){ return name; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        return new GenChunk("", name, "");
    }
}
