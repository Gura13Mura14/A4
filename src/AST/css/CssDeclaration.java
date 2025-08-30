package AST.css;

import AST.ASTNode;
import CodeGen.*;

import java.util.List;

public class CssDeclaration implements ASTNode {
  public final String property;
  public final List<String> values;

  public CssDeclaration(String property, List<String> values) {
    this.property = property;
    this.values = values;
  }

  @Override
  public String toGrammarString(String indent) {
    return indent + "declaration: " + property + ": " + String.join(" ", values) + ";\n";
  }

  @Override
  public GenChunk generate(GenCtx ctx) {
    String css = "  " + property + ": " + String.join(" ", values) + ";\n";
    return new GenChunk("", "", css);
  }
}
