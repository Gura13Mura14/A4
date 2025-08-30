package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

import java.util.stream.Collectors;

public class ImportSpecifier implements ASTNode {
    public static class Specifier {
        private String name;
        private String alias;
        public Specifier(String name, String alias) { this.name = name; this.alias = alias; }
        public String getName() { return name; }
        public String getAlias() { return alias; }
        @Override public String toString() { return alias == null ? name : name + " as " + alias; }
    }

    private java.util.List<Specifier> specifiers;

    public ImportSpecifier() { this.specifiers = new java.util.ArrayList<>(); }
    public void addSpecifier(String name, String alias) { this.specifiers.add(new Specifier(name, alias)); }
    public java.util.List<Specifier> getSpecifiers() { return specifiers; }

    @Override public String toString() { return "\nImportSpecifier{" + specifiers + "}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String body = specifiers.stream()
                .map(s -> s.getAlias() == null ? s.getName() : (s.getName() + " as " + s.getAlias()))
                .collect(Collectors.joining(", "));
        return new GenChunk("", "{ " + body + " }", "");
    }
}
