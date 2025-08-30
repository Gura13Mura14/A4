package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Selector implements ASTNode {
    private String selector;
    public Selector(String selector) { this.selector = selector; }
    public String getSelector() { return selector; }

    @Override
    public String toString() { return "\nSelector{" + selector + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // selector عادة تُستخدم بيانياً (metadata) ــ لا تنتج JS مباشر.
        return new GenChunk("", "", "");
    }
}
