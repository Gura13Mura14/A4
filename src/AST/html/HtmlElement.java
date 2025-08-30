package AST.html;

import AST.ASTNode;
import CodeGen.*;
import java.util.*;

public class HtmlElement implements ASTNode {
  public String tagName;
  public List<HtmlAttribute> attributes;
  public List<ASTNode> children;

  public HtmlElement(String tagName, List<HtmlAttribute> attributes, List<ASTNode> children) {
    this.tagName = tagName;
    this.attributes = attributes == null ? new ArrayList<>() : attributes;
    this.children = children == null ? new ArrayList<>() : children;
  }

  public String getTagName() { return tagName; }
  public List<HtmlAttribute> getAttributes() { return attributes; }
  public List<ASTNode> getChildren() { return children; }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("<").append(tagName);
    for (HtmlAttribute attr : attributes) {
      sb.append(" ").append(attr.toString());
    }
    sb.append(">...</").append(tagName).append(">");
    return sb.toString();
  }


  @Override
  public String toGrammarString(String indent) { return ""; }

  @Override
  public GenChunk generate(GenCtx ctx) {
    return generate(ctx, new HashSet<>());
  }

  // نسخة محمية مع تتبع العناصر
  private GenChunk generate(GenCtx ctx, Set<ASTNode> visited) {
    // إذا سبق وزرنا هذا العنصر، نوقف هنا
    if (visited.contains(this)) {
      return GenChunk.empty();
    }
    visited.add(this);

    StringBuilder sb = new StringBuilder();

    // فتح التاغ مع الصفات
    sb.append("<").append(tagName);
    for (HtmlAttribute a : attributes) {
      sb.append(" ").append(a.toString());
    }

    // self-closing شائعة
    Set<String> selfClosing = Set.of("img", "input", "br", "hr", "meta", "link");
    boolean sc = selfClosing.contains(tagName.toLowerCase()) && children.isEmpty();

    if (sc) {
      sb.append(" />");
      return new GenChunk(sb.toString(), "", "");
    }

    sb.append(">");

    // أولاد
    GenChunk kids = GenChunk.empty();
    for (ASTNode ch : children) {
      if (ch instanceof HtmlElement) {
        kids = kids.plus(((HtmlElement) ch).generate(ctx, visited));
      } else {
        kids = kids.plus(ch.generate(ctx));
      }
    }

    sb.append(kids.html);
    sb.append("</").append(tagName).append(">");

    return new GenChunk(sb.toString(), kids.js, "");
  }

}
