package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.ArrayList;
import java.util.List;

public class ArrowMethod implements ASTNode {
    private String modifier;
    private String name;
    private List<String> parameters = new ArrayList<>();
    private String returnType;
    private Block block;
    private boolean hasArrow;

    // --- Constructors ---
    public ArrowMethod() {}

    public ArrowMethod(Modifier modifier, String name, ParameterList parameterList, String returnType) {
        this.modifier = modifier != null ? modifier.toString() : null;
        this.name = name;
        if (parameterList != null) {
            for (Parameter param : parameterList.getParameters()) {
                this.parameters.add(param.getName());
            }
        }
        this.returnType = returnType;
    }

    // --- Parameter control ---
    public void addParameter(String param) {
        if (param != null) {
            parameters.add(param);
        }
    }

    public List<String> getParameters() {
        return parameters;
    }

    // --- Modifier ---
    public void setModifier(String modifier) {
        this.modifier = modifier;
    }

    public String getModifier() {
        return modifier;
    }

    public boolean isAsync() {
        return "async".equals(modifier);
    }

    // --- Name ---
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // --- Return Type ---
    public void setReturnType(String returnType) {
        this.returnType = returnType;
    }

    public String getReturnType() {
        return returnType;
    }

    // --- Block ---
    public void setBlock(Block block) {
        this.block = block;
    }

    public Block getBlock() {
        return block;
    }

    // --- Arrow flag ---
    public void setHasArrow(boolean hasArrow) {
        this.hasArrow = hasArrow;
    }

    public boolean hasArrow() {
        return hasArrow;
    }

    // --- toString ---
    @Override
    public String toString() {
        return toInlineString();
    }

    public String toInlineString() {
        StringBuilder sb = new StringBuilder();

        if (modifier != null) {
            sb.append(modifier).append(" ");
        }

        if (name != null) {
            sb.append(name);
        }

        sb.append("(").append(String.join(", ", parameters)).append(")");

        if (returnType != null) {
            sb.append(": ").append(returnType);
        }

        sb.append(" => ");

        if (block != null) {
            sb.append(block.toString());
        } else {
            sb.append("{ }");
        }

        return sb.toString();
    }

    // --- toGrammarString(int indent) ---
    public String toGrammarString(int indent) {
        StringBuilder sb = new StringBuilder();
        String prefix = "  ".repeat(indent);

        sb.append(prefix).append("arrowMethod\n");

        if (modifier != null) {
            sb.append(prefix).append("  MODIFIER: ").append(modifier).append("\n");
        }

        if (name != null) {
            sb.append(prefix).append("  NAME: ").append(name).append("\n");
        }

        sb.append(prefix).append("  parameterList: (");
        sb.append(String.join(", ", parameters));
        sb.append(")\n");

        if (returnType != null) {
            sb.append(prefix).append("  RETURN_TYPE: ").append(returnType).append("\n");
        }

        if (hasArrow) {
            sb.append(prefix).append("  ARROW: =>\n");
        }

        sb.append(prefix).append("  body:\n");
        if (block != null) {
            sb.append(block.toGrammarString(String.valueOf(indent + 2)));
        } else {
            sb.append(prefix).append("    {}\n");
        }

        return sb.toString();
    }


    @Override
    public GenChunk generate(GenCtx ctx) {
        String params = String.join(", ", parameters);
        GenChunk body = (block != null) ? block.generate(ctx) : GenChunk.empty();
        String asyncPrefix = isAsync() ? "async " : "";

        String arrow = "= " + asyncPrefix + "(" + params + ") => " + JsEmit.ensureBlock(body.js);

        String js;
        if (ctx.inClass()) {
            // داخل كلاس → خاصية كلاس حديثة
            js = this.name + " " + arrow + "\n";
        } else {
            // خارج كلاس → const
            js = "const " + this.name + " " + arrow + ";\n";
        }
        return new GenChunk("", js, "");
    }
}
