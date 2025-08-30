package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class ObjectType implements ASTNode {
    private java.util.List<TypeWithList> types = new java.util.ArrayList<>();
    public void addType(String identifier, ASTNode list) { this.types.add(new TypeWithList(identifier, list)); }
    public java.util.List<TypeWithList> getTypes(){ return types; }

    @Override public String toString(){ return "\nObjectType{types=" + types + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        // معلومات نوعية فقط (TS) — لا كود JS
        return new GenChunk("", "", "");
    }

    public static class TypeWithList {
        private String identifier;
        private ASTNode list;
        public TypeWithList(String identifier, ASTNode list){ this.identifier = identifier; this.list = list; }
        public String getIdentifier(){ return identifier; }
        public ASTNode getList(){ return list; }
        @Override public String toString(){ return "\nTypeWithList{identifier='" + identifier + '\'' + (list!=null? ", list=" + list:"") + "\n}"; }
    }
}
