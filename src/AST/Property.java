package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Property implements ASTNode {
    private String name;
    private ASTNode value;

    public Property(String name, ASTNode value){ this.name = name; this.value = value; }
    public String getName(){ return name; }
    public ASTNode getValue(){ return value; }

    @Override public String toString(){ return "\nProperty{name=" + name + ", value=" + value + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // كتعريف مستقل: رجّع الاسم (يستعمل بمواضع مثل التهيئة)
        return new GenChunk("", name, "");
    }
}
