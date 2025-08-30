package CodeGen;

import java.util.regex.*;

public class Utils {

    public static String escHtml(String s) {
        if (s == null) return "";
        return s
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    public static boolean isAngularStar(String name) { // *ngIf, *ngFor
        return name != null && name.startsWith("*");
    }

    public static boolean isPropBinding(String name) { // [src], [routerLink]
        return name != null && name.startsWith("[") && name.endsWith("]");
    }

    public static boolean isEventBinding(String name) { // (click), (submit)
        return name != null && name.startsWith("(") && name.endsWith(")");
    }

    public static boolean isTwoWayBinding(String name) { // [(ngModel)]
        return name != null && name.startsWith("[(") && name.endsWith(")]");
    }

    public static String stripBrackets(String name) {
        if (name == null) return "";
        if ((name.startsWith("[(") && name.endsWith(")]"))) return name.substring(2, name.length()-2);
        if ((name.startsWith("[") && name.endsWith("]")))   return name.substring(1, name.length()-1);
        if ((name.startsWith("(") && name.endsWith(")")))   return name.substring(1, name.length()-1);
        return name;
    }

    // بسيط لـ "let x of expr"
    public static String[] parseNgFor(String val) {
        // يتوقع: let <item> of <expr>
        Pattern p = Pattern.compile("\\s*let\\s+(\\w+)\\s+of\\s+(.+)\\s*");
        Matcher m = p.matcher(val == null ? "" : val);
        if (m.matches()) {
            return new String[]{ m.group(1), m.group(2) };
        }
        return null;
    }
}
