package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ObjectDeclaration implements ASTNode {
    private ASTNode propertyOrObjectName;
    private ObjectInit objectInit;

    public ObjectDeclaration(ASTNode propertyOrObjectName, ObjectInit objectInit) {
        this.propertyOrObjectName = propertyOrObjectName;
        this.objectInit = objectInit;
    }

    private String extractName() {
        if (propertyOrObjectName instanceof Property p) return p.getName();
        if (propertyOrObjectName instanceof ObjectName on) return on.getName();
        return String.valueOf(propertyOrObjectName);
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String name = extractName();
        GenChunk init = (objectInit != null) ? objectInit.generate(ctx) : GenChunk.empty();

        String js;
        if (ctx.inClass()) {
            // داخل كلاس: عالأغلب تهيئة حقل
            js = name + " = " + (init.js == null || init.js.isBlank() ? "{}" : init.js) + ";\n";
        } else {
            js = "const " + name + " = " + (init.js == null || init.js.isBlank() ? "{}" : init.js) + ";\n";
        }
        return new GenChunk("", js, "");
    }

    @Override public String toString() {
        return "\nObjectDeclaration{propertyOrObjectName=" + propertyOrObjectName + ", objectInit=" + objectInit + "\n}";
    }
}
