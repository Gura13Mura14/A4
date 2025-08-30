package AST.css;

import AST.ASTNode;
import CodeGen.*;

import java.util.List;

public class CssSelectorList implements ASTNode {
  public final List<String> selectors;

  public CssSelectorList(List<String> selectors) {
    this.selectors = selectors;
  }

  @Override
  public String toGrammarString(String indent) {
    return indent + "selectors: " + String.join(", ", selectors) + "\n";
  }

  @Override
  public GenChunk generate(GenCtx ctx) {
    // لو استُخدمت (اختياري) – نعيد CSS فارغ هون
    return GenChunk.empty();
  }
}
