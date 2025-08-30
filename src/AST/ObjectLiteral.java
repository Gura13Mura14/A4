package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.stream.Collectors;

public class ObjectLiteral implements ASTNode {
    private java.util.List<Property> properties = new java.util.ArrayList<>();

    public void addProperty(Property p){ properties.add(p); }
    public java.util.List<Property> getProperties(){ return properties; }

    @Override public String toString(){ return "\nObjectLiteral{properties=" + properties + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String json = properties.stream().map(p -> {
            String k = p.getName();
            ASTNode v = p.getValue();
            String vjs = (v == null) ? "undefined" : CodeGen.JsEmit.removeTrailingSemicolon(v.generate(ctx).js);
            String keyOut = JsEmit.isIdentifier(k) ? k : JsEmit.quoteIfNeeded(k);
            return keyOut + ": " + vjs;
        }).collect(Collectors.joining(", "));
        return new GenChunk("", "{ " + json + " }", "");
    }
}
