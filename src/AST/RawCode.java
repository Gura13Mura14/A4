package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class RawCode implements ASTNode {
    private final String code;

    public RawCode(String code) {
        this.code = (code == null) ? "" : code;
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        return new GenChunk("", code, "");
    }

    @Override
    public String toString() {
        return "RawCode{" + code + "}";
    }
}
