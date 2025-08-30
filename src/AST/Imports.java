package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

import java.util.List;
import java.util.stream.Collectors;

public class Imports implements ASTNode {
    private java.util.List<String> imports;

    public Imports() { this.imports = new java.util.ArrayList<>(); }
    public void addChild(String child){ this.imports.add(child); }
    public java.util.List<String> getImports() { return imports; }

    @Override public String toString() { return "\nImports{" + imports + " '}'"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // نرجّع تمثيل JS Array لو حبيت تستخدمها لاحقًا
        String arr = "[" + imports.stream().collect(Collectors.joining(", ")) + "]";
        return new GenChunk("", arr, "");
    }
}
