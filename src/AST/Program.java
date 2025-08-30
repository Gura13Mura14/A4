package AST;

import AST.jasmine.JasmineDescribe;
import AST.jasmine.JasmineStatement;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class Program implements ASTNode {
    private final java.util.List<ASTNode> body = new java.util.ArrayList<>();
    public void addElement(ASTNode e){ if (e != null) body.add(e); }
    public java.util.List<ASTNode> getBody(){ return body; }

    @Override public String toString(){ return toGrammarString(0); }
    public String toGrammarString(int indent){ String prefix = "  ".repeat(indent);
        StringBuilder sb = new StringBuilder();
        sb.append(prefix).append("program\n");
        for (ASTNode element : body) {
            if (element instanceof ASTNode) {
                if (element instanceof JasmineStatement jsStmt) {
                    sb.append(jsStmt.toGrammarString(indent + 1));
                } else if (element instanceof JasmineDescribe jd) {
                    sb.append(jd.toGrammarString(indent + 1));
                } else if (element instanceof ArrowMethod am) {
                    sb.append(am.toGrammarString(indent + 1));
                } else if (element instanceof Statement st && st.getStatement() != null) {
                    sb.append(prefix).append("  statement\n");
                    sb.append(st.getStatement().toString()).append("\n"); // أو toGrammarString لو متوفرة
                } else {
                    sb.append(prefix).append("  ").append(element.toString()).append("\n");
                }
            }
        }

        return sb.toString();
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        GenChunk out = GenChunk.empty();
        for (ASTNode n : body) {
            if (n == null) continue;
            out = out.plus(n.generate(ctx));
        }
        return out;
    }
}
