package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class TsStatement implements ASTNode {
    @Override
    public String toString() { return "TsStatement{}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // placeholder — معظم الحالات تُحوّلها visitor إلى هيكل AST أعمق
        return new GenChunk("", "// ts-statement (placeholder)\n", "");
    }
}
