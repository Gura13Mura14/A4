package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.ArrayList;
import java.util.List;

public class CallingMethod implements ASTNode {
    private String methodName;
    private List<Argument> arguments;
    private List<Object> chainedCalls;

    public CallingMethod(String methodName) {
        this.methodName = methodName;
        this.arguments = new ArrayList<>();
        this.chainedCalls = new ArrayList<>();
    }

    public void addArgument(ASTNode argument) {
        arguments.add(new Argument(argument, false));
    }

    public void addSpreadArgument(ASTNode argument) {
        arguments.add(new Argument(argument, true));
    }

    public List<Argument> getArguments() {
        return arguments;
    }

    public void addChainedCall(Object chainedCall) {
        if (chainedCall != null) chainedCalls.add(chainedCall);
    }

    public List<Object> getChainedCalls() {
        return chainedCalls;
    }

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        List<String> args = new ArrayList<>();
        for (Argument a : arguments) {
            String exprJs = "";
            if (a.getExpression() instanceof ASTNode) {
                ASTNode node = (ASTNode) a.getExpression();
                GenChunk g = node.generate(ctx);
                exprJs = JsEmit.removeTrailingSemicolon(g.js);
            } else if (a.getExpression() != null) {
                exprJs = a.getExpression().toString();
            }

            if (a.isSpread()) exprJs = "..." + exprJs;
            args.add(exprJs);
        }

        String base = methodName + "(" + JsEmit.join(args) + ")";

        // سلاسل النداء (مثل .map(...).filter(...))
        if (chainedCalls != null) {
            for (Object ch : chainedCalls) {
                if (ch instanceof CallingMethod) {
                    CallingMethod cm = (CallingMethod) ch;
                    GenChunk cg = cm.generate(ctx);
                    String tail = JsEmit.removeTrailingSemicolon(cg.js);
                    // لو tail بيعطي "f(...)" فقط، سبقه بنقطة
                    if (!tail.startsWith(".")) tail = "." + tail;
                    base += tail;
                } else if (ch instanceof String) {
                    String s = (String) ch;
                    base += "." + s; // خاصية مثلاً
                } else if (ch instanceof ASTNode) {
                    ASTNode node = (ASTNode) ch;
                    String t = JsEmit.removeTrailingSemicolon(node.generate(ctx).js);
                    if (!t.startsWith(".")) t = "." + t;
                    base += t;
                } else {
                    base += "/* TODO chained */";
                }
            }
        }

        return new GenChunk("", base, "");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CallingMethod {\n");
        sb.append("  methodName: ").append(methodName).append(",\n");
        sb.append("  arguments: [\n");
        for (Argument arg : arguments) {
            sb.append("    ").append(arg).append(",\n");
        }
        sb.append("  ],\n");
        sb.append("  chainedCalls: [\n");
        for (Object chained : chainedCalls) {
            sb.append("    ").append(chained).append(",\n");
        }
        sb.append("  ]\n");
        sb.append("}");
        return sb.toString();
    }

    public static class Argument {
        private ASTNode expression;
        private boolean spread;

        public Argument(ASTNode expression, boolean spread) {
            this.expression = expression;
            this.spread = spread;
        }

        public ASTNode getExpression() {
            return expression;
        }

        public boolean isSpread() {
            return spread;
        }

        @Override
        public String toString() {
            return (spread ? "..." : "") + expression;
        }
    }
}
