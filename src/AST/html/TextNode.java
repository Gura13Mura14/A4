package AST.html;

import AST.ASTNode;
import CodeGen.*;
public class TextNode implements ASTNode {
  public String text;

  public TextNode(String text) {
    this.text = text;
  }

  @Override
  public String toString() {
    return text;
  }

  @Override
  public String toGrammarString(String indent) {
    return "";
  }

  @Override
  public GenChunk generate(GenCtx ctx) {
    // نص عادي
    return new GenChunk(Utils.escHtml(text), "", "");
  }
}
