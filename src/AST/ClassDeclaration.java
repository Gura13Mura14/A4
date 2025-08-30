package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.ArrayList;
import java.util.List;

public class ClassDeclaration implements ASTNode {
    private ASTNode modifier;
    private String name;
    private String parentOrInterface;
    private List<ClassMember> members;

    public ClassDeclaration(ASTNode modifier, String name, String parentOrInterface) {
        this.modifier = modifier;
        this.name = name;
        this.parentOrInterface = parentOrInterface;
        this.members = new ArrayList<>();
    }

    public void addMember(ClassMember member) { members.add(member); }
    public ASTNode getModifier() { return modifier; }
    public String getName() { return name; }
    public String getParentOrInterface() { return parentOrInterface; }
    public List<ClassMember> getMembers() { return members; }

    @Override
    public String toString() {
        return "ClassDeclaration{" +
                modifier + '\'' +
                ", name='" + name + '\'' +
                ", parentOrInterface='" + parentOrInterface + '\'' +
                "\nmembers:" + members +
                "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String extendsPart = (parentOrInterface != null && !parentOrInterface.isBlank())
                ? " extends " + parentOrInterface : "";
        StringBuilder body = new StringBuilder();
        ctx.pushClass(name);
        for (ClassMember m : members) {
            GenChunk g = (m != null) ? m.generate(ctx) : GenChunk.empty();
            body.append(JsEmit.indent(g.js, 2));
            if (!g.js.endsWith("\n")) body.append("\n");
        }
        ctx.popClass();

        String js = "class " + name + extendsPart + " {\n" + body + "}\n";
        return new GenChunk("", js, "");
    }
}