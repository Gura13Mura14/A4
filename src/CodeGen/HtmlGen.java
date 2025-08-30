package CodeGen;

import AST.ASTNode;
import AST.html.HtmlAttribute;
import AST.html.HtmlElement;
import AST.html.Interpolation;
import AST.html.TextNode;

import java.util.List;
import java.util.Set;

public class HtmlGen {

    private final StringBuilder output = new StringBuilder();
    private int indentLevel = 0;

    private static final Set<String> SELF_CLOSING_TAGS = Set.of(
            "img", "input", "br", "hr", "meta", "link"
    );

    private String indent() {
        return "  ".repeat(indentLevel);
    }

    public String generate(List<ASTNode> nodes) {
        for (ASTNode node : nodes) {
            visit(node);
        }
        return output.toString();
    }

    private void visit(ASTNode node) {
        if (node instanceof HtmlElement) {
            visitHtmlElement((HtmlElement) node);
        } else if (node instanceof TextNode) {
            visitTextNode((TextNode) node);
        } else if (node instanceof Interpolation) {
            visitInterpolation((Interpolation) node);
        }
    }

    private void visitHtmlElement(HtmlElement element) {
        String tagName = element.getTagName();
        List<HtmlAttribute> attributes = element.getAttributes();
        List<ASTNode> children = element.getChildren();

        HtmlAttribute ngIf = findAttribute(attributes, "*ngIf");
        HtmlAttribute ngFor = findAttribute(attributes, "*ngFor");

        if (ngIf != null) {
            output.append(indent()).append("<!-- ngIf: ").append(ngIf.getValue()).append(" -->\n");
        }
        if (ngFor != null) {
            output.append(indent()).append("<!-- ngFor: ").append(ngFor.getValue()).append(" -->\n");
        }

        emitHtmlTag(tagName, attributes, children);
    }

    private void emitHtmlTag(String tagName, List<HtmlAttribute> attributes, List<ASTNode> children) {
        output.append(indent()).append("<").append(tagName);

        for (HtmlAttribute attr : attributes) {
            output.append(" ").append(attr.toString());
        }

        boolean isSelfClosing = SELF_CLOSING_TAGS.contains(tagName.toLowerCase()) && children.isEmpty();
        if (isSelfClosing) {
            output.append(" />\n");
            return;
        }

        output.append(">");

        boolean hasInlineContent = children.size() == 1 &&
                (children.get(0) instanceof TextNode || children.get(0) instanceof Interpolation);

        if (hasInlineContent) {
            // Print inline (no newline)
            visit(children.get(0));
            output.append("</").append(tagName).append(">\n");
        } else {
            output.append("\n");
            indentLevel++;
            for (ASTNode child : children) {
                visit(child);
            }
            indentLevel--;
            output.append(indent()).append("</").append(tagName).append(">\n");
        }
    }

    private void visitTextNode(TextNode node) {
        output.append(node.text);  // لا نضيف سطر جديد هنا، لأنه inline
    }

    private void visitInterpolation(Interpolation node) {
        output.append("{{ ").append(node.expression).append(" }}");
    }

    private HtmlAttribute findAttribute(List<HtmlAttribute> attributes, String name) {
        for (HtmlAttribute attr : attributes) {
            if (attr.getName().equals(name)) {
                return attr;
            }
        }
        return null;
    }
}