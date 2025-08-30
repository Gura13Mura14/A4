package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Modifier implements ASTNode {
    private String type;
    public Modifier(String type){ this.type = type; }
    public String getType(){ return type; }
    @Override public String toString(){ return "\nModifier{" + type + '}'; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // ما منولّد JS لوحده—يُستخدم ضمن تعريفات أخرى
        return GenChunk.empty();
    }
}
