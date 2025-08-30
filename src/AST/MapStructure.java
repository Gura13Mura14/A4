package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.Map;

public class MapStructure implements ASTNode {
    private java.util.Map<ItemsStructures, ItemsStructures> entries = new java.util.LinkedHashMap<>();

    public MapStructure() {}
    public void addEntry(ItemsStructures key, ItemsStructures value) { this.entries.put(key, value); }
    public java.util.Map<ItemsStructures, ItemsStructures> getEntries() { return entries; }

    @Override public String toString() { return "\nMapStructure{" + entries + '}'; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("{ ");
        boolean first = true;
        for (Map.Entry<ItemsStructures, ItemsStructures> e : entries.entrySet()) {
            String k = e.getKey().generate(ctx).js;
            String v = e.getValue().generate(ctx).js;
            if (!first) sb.append(", ");
            // اسم معرف بدون اقتباس مسموح، غير هيك منقتبس
            String keyOut = JsEmit.isIdentifier(k) || JsEmit.isQuoted(k) ? k.trim() : JsEmit.quoteIfNeeded(k);
            sb.append(keyOut).append(": ").append(v);
            first = false;
        }
        sb.append(" }");
        return new GenChunk("", sb.toString(), "");
    }
}
