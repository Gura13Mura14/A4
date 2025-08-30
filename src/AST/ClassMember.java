package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class ClassMember implements ASTNode {
    private ASTNode member;

    public ClassMember(ASTNode member) { this.member = member; }
    public ASTNode getMember() { return member; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        if (member instanceof ASTNode) {
            String js = ((ASTNode) member).generate(ctx).js;
            return new GenChunk("", js, "");
        }
        return GenChunk.empty();
    }



    @Override public String toString(){ return "\nClassMember{" + member + "}"; }
}