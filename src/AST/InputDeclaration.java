package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class InputDeclaration implements ASTNode {
    private Literal literal;
    private Property property;

    public InputDeclaration(Literal literal, Property property) {
        this.literal = literal; this.property = property;
    }

    public Literal getLiteral() { return literal; }
    public Property getProperty() { return property; }

    @Override
    public String toString() {
        return "\nInputDeclaration{" + literal + property + '\'' + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String propName = (property != null) ? property.getName() : "/*prop*/";

        String valueJs = (literal != null) ? JsEmit.removeTrailingSemicolon(literal.generate(ctx).js) : "undefined";

        String js;
        if (ctx.inClass()) {
            // ميدان كلاس حديث (class field)
            js = propName + " = " + valueJs + ";\n";
        } else {
            js = "const " + propName + " = " + valueJs + ";\n";
        }
        return new GenChunk("", js, "");
    }
}
