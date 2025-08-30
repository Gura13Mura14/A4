package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.ArrayList;
import java.util.List;

public class NgOn implements ASTNode {
    private String type; // Either NGONINIT or NGONCHANGES
    public ParameterList parameters; // List of parameters
    private String returnType; // Optional return type
    private Block block; // Block content

    public NgOn(String type, ParameterList parameters, String returnType, Block block) {
        this.type = type;
        this.parameters = parameters;
        this.returnType = returnType;
        this.block = block;
    }

    public String getType() {
        return type;
    }


    public String getReturnType() {
        return returnType;
    }

    public Block getBlock() {
        return block;
    }

    @Override
    public String toString() {
        return "\nNgOn{" +
                "type='" + type + '\'' +
                parameters +
                ", returnType='" + (returnType != null ? returnType : "void") + '\'' +
                block +
                "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String methodName;
        String t = (type == null ? "" : type.trim().toLowerCase());
        if (t.contains("oninit"))      methodName = "ngOnInit";
        else if (t.contains("onchanges")) methodName = "ngOnChanges";
        else methodName = type != null ? type : "ngOn";

        List<String> params = new ArrayList<>();
        if (parameters != null) {
            for (Parameter p : parameters.getParameters()) params.add(p.getName());
        }
        GenChunk b = (block != null) ? block.generate(ctx) : GenChunk.empty();
        String js = methodName + "(" + JsEmit.join(params) + ") " + JsEmit.ensureBlock(b.js) + "\n";
        return new GenChunk("", js, "");
    }
}
