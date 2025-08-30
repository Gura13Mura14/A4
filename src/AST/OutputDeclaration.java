package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class OutputDeclaration implements ASTNode {
    private Literal literal;
    private ObjectDeclaration objectDeclaration;

    public OutputDeclaration(Literal literal, ObjectDeclaration objectDeclaration) {
        this.literal = literal; this.objectDeclaration = objectDeclaration;
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // إذا فيه ObjectDeclaration منولّده. غير هيك منسقط literal كسطر تعبير.
        if (objectDeclaration != null) return objectDeclaration.generate(ctx);
        if (literal != null) {
            String js = CodeGen.JsEmit.line(literal.generate(ctx).js) + "\n";
            return new GenChunk("", js, "");
        }
        return new GenChunk("", "// TODO OutputDeclaration w/o data\n", "");
    }

    @Override
    public String toString() {
        return "\nOutputDeclaration{literal=" + literal + ", objectDeclaration=" + objectDeclaration + "\n}";
    }
}
