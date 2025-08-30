package AST.html;

import AST.ASTNode;
import CodeGen.*;

public class Interpolation implements ASTNode {
  public String expression;

  public Interpolation(String expression) {
    this.expression = expression;
  }

  @Override
  public String toString() {
    return "{{ " + expression + " }}";
  }

  @Override
  public String toGrammarString(String indent) {
    return "";
  }

  @Override
  public GenChunk generate(GenCtx ctx) {
    // نخليها كنص {{ expr }} والـ runtime.js بيتعامل معها
    String html = "{{ " + expression + " }}";
    return new GenChunk(html, "", "");
  }
}
