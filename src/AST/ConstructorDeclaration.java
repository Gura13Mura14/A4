package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.ArrayList;
import java.util.List;

public class ConstructorDeclaration implements ASTNode {
    private ParameterList parameters;
    private Block block;

    public ConstructorDeclaration(ParameterList parameters, Block block) {
        this.parameters = parameters;
        this.block = block;
    }

    public Block getBlock() { return block; }
    public ParameterList getParameters() { return parameters; }

    @Override
    public String toString() {
        return "\nConstructorDeclaration{" + parameters + block + "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        List<String> params = new ArrayList<>();
        if (parameters != null) {
            for (Parameter p : parameters.getParameters()) params.add(p.getName());
        }
        GenChunk b = (block != null) ? block.generate(ctx) : GenChunk.empty();
        String js = "constructor(" + JsEmit.join(params) + ") " + JsEmit.ensureBlock(b.js) + "\n";
        return new GenChunk("", js, "");
    }
}