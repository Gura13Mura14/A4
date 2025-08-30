package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

public class VariableDeclaration implements ASTNode {
    private String modifier;       // Optional modifier (e.g. public, private)
    private String type;           // Optional type (e.g. int, String)
    private String name;           // Variable name (IDENTIFIER)
    private ASTNode expression;    // Optional type annotation expression (COLON expression)
    private ASTNode initialValue;  // Optional initial value (EQUAL expression)
    private String alias;          // Optional alias (AS IDENTIFIER)

    public VariableDeclaration(String modifier, String type, String name, ASTNode expression, ASTNode initialValue, String alias) {
        this.modifier = modifier;
        this.type = type;
        this.name = name;
        this.expression = expression;
        this.initialValue = initialValue;
        this.alias = alias;
    }

    // Getters
    public String getModifier() {
        return modifier;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public ASTNode getExpression() {
        return expression;
    }

    public ASTNode getInitialValue() {
        return initialValue;
    }

    public String getAlias() {
        return alias;
    }

    // Setters (اختياري، تحطهم لو حابب تعدل القيم بعد الإنشاء)
    public void setModifier(String modifier) {
        this.modifier = modifier;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setExpression(ASTNode expression) {
        this.expression = expression;
    }

    public void setInitialValue(ASTNode initialValue) {
        this.initialValue = initialValue;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    @Override
    public String toString() {
        return "VariableDeclaration{" +
                "modifier='" + (modifier != null ? modifier : "") + '\'' +
                ", type='" + (type != null ? type : "") + '\'' +
                ", name='" + name + '\'' +
                ", expression=" + (expression != null ? expression.toString() : "null") +
                ", initialValue=" + (initialValue != null ? initialValue.toString() : "null") +
                ", alias='" + (alias != null ? alias : "") + '\'' +
                '}';
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String kind = "let";
        if (modifier != null && modifier.equalsIgnoreCase("const")) kind = "const";
        // if `type` contains const/let/var prefer it:
        if (type != null) {
            String t = type.trim().toLowerCase();
            if ("const".equals(t) || "let".equals(t) || "var".equals(t)) kind = t;
        }

        String valueJs = "undefined";
        if (initialValue != null) {
            GenChunk g = initialValue.generate(ctx);
            valueJs = (g != null && g.js != null && !g.js.isBlank()) ? JsEmit.removeTrailingSemicolon(g.js) : initialValue.toString();
        } else if (expression != null) {
            GenChunk g = expression.generate(ctx);
            valueJs = (g != null && g.js != null && !g.js.isBlank()) ? JsEmit.removeTrailingSemicolon(g.js) : expression.toString();
        }

        String js = kind + " " + name + " = " + valueJs + ";";
        return new GenChunk("", js + "\n", "");
    }
}