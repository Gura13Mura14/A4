package AST.css;

import AST.ASTNode;
import CodeGen.*;

import java.util.*;

public class Stylesheet implements ASTNode {
  public final List<CssRule> rules;

  public Stylesheet(List<CssRule> rules) {
    this.rules = rules == null ? new ArrayList<>() : rules;
  }

  @Override
  public String toGrammarString(String indent) {
    StringBuilder sb = new StringBuilder(indent + "stylesheet:\n");
    for (CssRule rule : rules)
      sb.append(rule.toGrammarString(indent + "  "));
    return sb.toString();
  }

  @Override
  public GenChunk generate(GenCtx ctx) {
    GenChunk acc = GenChunk.empty();
    for (CssRule r : rules) acc = acc.plus(r.generate(ctx));
    return acc;
  }
}
