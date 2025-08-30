package AST.css;

import AST.ASTNode;
import CodeGen.*;
import java.util.*;

public class CssRule implements ASTNode {
  public final List<List<String>> selectors; // كل selector هو قائمة أجزاء
  public final List<CssDeclaration> declarations;

  public CssRule(List<List<String>> selectors, List<CssDeclaration> declarations) {
    this.selectors = selectors == null ? new ArrayList<>() : selectors;
    this.declarations = declarations == null ? new ArrayList<>() : declarations;
  }

  @Override
  public String toGrammarString(String indent) {
    StringBuilder sb = new StringBuilder(indent + "cssRule:\n");
    for (List<String> selParts : selectors) {
      sb.append(indent).append("  selector:\n");
      for (String part : selParts) {
        sb.append(indent).append("    ").append(part).append("\n");
      }
    }
    for (CssDeclaration decl : declarations)
      sb.append(decl.toGrammarString(indent + "  "));
    return sb.toString();
  }

  @Override
  public GenChunk generate(GenCtx ctx) {
    StringBuilder out = new StringBuilder();
    for (List<String> selectorParts : selectors) {
      // ركّب السلكتور من الأجزاء (نفس منطقك في CssGen)
      StringBuilder sel = new StringBuilder();
      boolean first = true;
      for (String part : selectorParts) {
        if (!first) sel.append(" ");
        first = false;
        if (part.startsWith("class:")) sel.append(part.substring("class:".length()));
        else if (part.startsWith("id:")) sel.append(part.substring("id:".length()));
        else if (part.startsWith("element:")) sel.append(part.substring("element:".length()));
        else if (part.startsWith("pseudo:")) sel.append(":").append(part.substring("pseudo:".length()));
        else sel.append(part);
      }
      String selectorStr = sel.toString().trim();
      if (selectorStr.isEmpty()) continue;

      out.append(selectorStr).append(" {\n");
      for (CssDeclaration d : declarations) {
        out.append(d.generate(ctx).css);
      }
      out.append("}\n\n");
    }
    return new GenChunk("", "", out.toString());
  }
}
