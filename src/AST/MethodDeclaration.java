package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.ArrayList;
import java.util.List;


public class MethodDeclaration implements ASTNode {
    private String name;                     // اسم الدالة
    private Modifier modifier;               // المعدّل (public, private, etc.)
    private ParameterList parameterList;     // قائمة المعاملات
    private String returnType;               // نوع الإرجاع (اختياري)
    private boolean isOptional;              // إذا وُجد ONEOR
    private boolean isUndefined;             // إذا وُجد Undefined
    private Block block;                     // جسم الدالة

    public MethodDeclaration(
            String name,
            Modifier modifier,
            ParameterList parameterList,
            String returnType,
            Block block,
            boolean isOptional,
            boolean isUndefined
    ) {
        this.name = name;
        this.modifier = modifier;
        this.parameterList = parameterList;
        this.returnType = returnType;
        this.block = block;
        this.isOptional = isOptional;
        this.isUndefined = isUndefined;
    }

    public String getName() {
        return name;
    }

    public Modifier getModifier() {
        return modifier;
    }

    public ParameterList getParameterList() {
        return parameterList;
    }

    public String getReturnType() {
        return returnType;
    }

    public boolean isOptional() {
        return isOptional;
    }

    public boolean isUndefined() {
        return isUndefined;
    }

    public Block getBlock() {
        return block;
    }

    @Override
    public String toString() {
        return "\nMethodDeclaration{" +
                "\n  name='" + name + '\'' +
                ",\n  modifier=" + modifier +
                ",\n  parameterList=" + parameterList +
                ",\n  returnType='" + (returnType != null ? returnType : "void") + '\'' +
                ",\n  isOptional=" + isOptional +
                ",\n  isUndefined=" + isUndefined +
                ",\n  block=" + block +
                "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        List<String> params = new ArrayList<>();
        if (parameterList != null) {
            for (Parameter p : parameterList.getParameters()) params.add(p.getName());
        }
        String asyncPrefix = (modifier != null && "async".equalsIgnoreCase(modifier.getType())) ? "async " : "";
        GenChunk body = (block != null) ? block.generate(ctx) : GenChunk.empty();

        // كود أسلوب داخل class (بدون كلمة function)
        String js = asyncPrefix + name + "(" + JsEmit.join(params) + ") " + JsEmit.ensureBlock(body.js) + "\n";
        return new GenChunk("", js, "");
    }
}
