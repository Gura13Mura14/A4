package AST;

import AST.Expressions.Expression;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ObjectName implements Expression {
    private Modifier modifier; // اختياري
    private String name; // اسم الكائن
    private ObjectType type; // النوع الاختياري

    public ObjectName(Modifier modifier, String name, ObjectType type) {
        this.modifier = modifier;
        this.name = name;
        this.type = type;
    }

    public Modifier getModifier() {
        return modifier;
    }

    public String getName() {
        return name;
    }

    public ObjectType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "\nObjectName{" +
                "modifier=" + (modifier != null ? modifier.toString() : "null") +
                ", name='" + name + '\'' +
                ", type=" + (type != null ? type.toString() : "null") +
                "\n}";
    }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // كتعـبير: برجع الاسم فقط
        return new GenChunk("", name, "");
    }
}
