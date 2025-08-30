package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class NgModuleNode implements ASTNode {
    private ObjectLiteral config;

    public NgModuleNode(ObjectLiteral config) { this.config = config; }
    public ObjectLiteral getConfig(){ return config; }

    @Override public String toString(){ return "\nNgModuleNode{config=" + config + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        GenChunk cfg = (config != null) ? config.generate(ctx) : GenChunk.empty();
        String js = "export const ngModule = " + (cfg.js == null || cfg.js.isBlank() ? "{}" : cfg.js) + ";\n";
        return new GenChunk("", js, "");
    }
}
