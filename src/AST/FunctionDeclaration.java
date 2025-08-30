package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.ArrayList;
import java.util.List;

public class FunctionDeclaration implements ASTNode {
    private String name;
    private ParameterList parameters;
    private String returnType;
    private Block block;

    public FunctionDeclaration(String name, ParameterList parameters, String returnType, Block block) {
        this.name = name; this.parameters = parameters; this.returnType = returnType; this.block = block;
    }

    public String getName() { return name; }
    public String getReturnType() { return returnType; }
    public Block getBlock() { return block; }
    public ParameterList getParameters() { return parameters; }

    @Override
    public String toString() {
        return "\nFunctionDeclaration{" +
                "\nname='" + name + '\'' +
                "," + parameters +
                ",\nreturnType='" + (returnType != null ? returnType : "void") + '\'' +
                "," + block +
                '}';
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        List<String> params = new ArrayList<>();
        if (parameters != null) {
            String list = parameters.generate(ctx).js;
            if (!list.isBlank()) params.add(list);
        }

        GenChunk body = (block != null) ? block.generate(ctx) : GenChunk.empty();
        String js = "function " + name + "(" + String.join(", ", params) + ") " + JsEmit.ensureBlock(body.js) + "\n";
        return new GenChunk("", js, "");
    }
}
