package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class PropertyDeclaration implements ASTNode {
    private Modifier modifier;
    private Property property;
    private ASTNode value;
    private String type;

    public PropertyDeclaration(Modifier modifier, Property property, ASTNode value, String type) {
        this.modifier = modifier; this.property = property; this.value = value; this.type = type;
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String name = (property != null ? property.getName() : "prop");
        String v = (value != null ? CodeGen.JsEmit.removeTrailingSemicolon(value.generate(ctx).js) : "undefined");

        String js;
        if (ctx.inClass()) {
            // class field
            js = name + " = " + v + ";\n";
        } else {
            // متغيّر أعلى النطاق
            js = "let " + name + " = " + v + ";\n";
        }
        return new GenChunk("", js, "");
    }

    @Override
    public String toString() {
        return "\nPropertyDeclaration{" +
                "\nmodifier=" + modifier +
                ", \nproperty=" + property +
                ",\n value=" +  value +
                (type != null ? ", \ntype='" + type + '\'' : "") +
                "\n}";
    }
}
