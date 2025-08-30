package AST.html;

import AST.ASTNode;
import CodeGen.GenChunk;
import CodeGen.GenCtx;

public class HtmlAttribute implements ASTNode {
  public String name;
  public String value;

  public HtmlAttribute(String name, String value) {
    this.name = name;
    this.value = value;
  }

  public String getName() { return name; }
  public String getValue() { return value; }

  @Override
  public String toString() {
    if (value == null) return name;
    return name + "=\"" + value + "\"";
  }

  @Override
  public String toGrammarString(String indent) {
    return indent + "HtmlAttribute(" + name + (value != null ? " = " + value : "") + ")";
  }

  @Override
  public GenChunk generate(GenCtx ctx) {
    // الصفات تتولّد كجزء من العنصر الأب، هون ما في HTML مستقل.
    return GenChunk.empty();
  }
}
