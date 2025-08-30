package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Template implements ASTNode {
    private String template;
    public Template(String template) { this.template = template; }
    public String getTemplate() { return template; }

    @Override
    public String toString() { return "\nTemplate{" + template + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // Template غالباً HTML — نعيده كـ html chunk كما هو (لا نهرب علامات)
        return new GenChunk(template == null ? "" : template, "", "");
    }
}
