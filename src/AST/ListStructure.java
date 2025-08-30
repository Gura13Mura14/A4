package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ListStructure implements ASTNode {
    private List<ItemsStructures> items;

    public ListStructure() { this.items = new ArrayList<>(); }
    public void addItem(ItemsStructures item) { this.items.add(item); }
    public List<ItemsStructures> getItems() { return items; }

    @Override public String toString() { return "\nListStructure{" + items + '}'; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String arr = items.stream()
                .map(it -> it.generate(ctx).js)
                .collect(Collectors.joining(", "));
        return new GenChunk("", "[" + arr + "]", "");
    }
}
