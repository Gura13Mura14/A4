package analyzer;

import AST.html.HtmlAttribute;
import symbol.RouterSymbol;
import java.util.*;

public class RouterSemantic {
    private final Set<String> validRoutePatterns;

    public RouterSemantic(Collection<String> validRoutes) {
        this.validRoutePatterns = new HashSet<>();
        for (String r : validRoutes) {
            if (r != null) {
                validRoutePatterns.add(normalize(r));
            }
        }
    }

    public void analyze(String tagName, List<HtmlAttribute> attributes, int line, int col) {
        List<RouterSymbol> errors = new ArrayList<>();
        List<String> usedRoutes = new ArrayList<>();

        for (HtmlAttribute attr : attributes) {
            if (!"routerLink".equals(attr.getName())) continue;

            String routeValue = normalize(attr.getValue());
            usedRoutes.add(routeValue);

            boolean matched = validRoutePatterns.stream().anyMatch(valid -> matchesRoute(valid, routeValue));
            if (!matched) {
                errors.add(new RouterSymbol(
                        "routerLink", routeValue, line, col, "UndefinedRoute"
                ));
            }
        }

        if (!errors.isEmpty()) {
            printRoutesTable(validRoutePatterns, usedRoutes);
            System.err.println("❌ Semantic Error: Undefined routerLink(s) found:");
            for (RouterSymbol e : errors) {
                System.err.printf("   → '%s' at line " + line + " column "
                        + col ,
                        e.getValue(), e.getLine(), e.getColumn());
            }
            System.exit(1); // وقف البرنامج بدون طباعة stack trace
        }
    }

    // -------- Helpers --------
    private String normalize(String route) {
        if (route == null) return "";
        String s = route.trim();
        if (s.startsWith("/")) s = s.substring(1);
        if (s.endsWith("/")) s = s.substring(0, s.length() - 1);
        return s;
    }

    private boolean matchesRoute(String pattern, String actual) {
        if (pattern.equals("**") || pattern.equals("*")) return true;
        if (pattern.equals(actual)) return true;

        String[] pParts = pattern.isEmpty() ? new String[0] : pattern.split("/");
        String[] aParts = actual.isEmpty() ? new String[0] : actual.split("/");
        if (pParts.length != aParts.length) return false;

        for (int i = 0; i < pParts.length; i++) {
            if (pParts[i].startsWith(":")) {
                if (aParts[i].isEmpty()) return false;
            } else if (!pParts[i].equals(aParts[i])) {
                return false;
            }
        }
        return true;
    }

    private void printRoutesTable(Set<String> validRoutes, List<String> usedRoutes) {
        System.err.println("\n--- Router Links Check ---");
        System.err.printf("%-20s | %-20s%n", "Valid Routes", "Used routerLink");
        System.err.println("---------------------+----------------------");
        int rows = Math.max(validRoutes.size(), usedRoutes.size());
        List<String> v = new ArrayList<>(validRoutes);
        List<String> u = new ArrayList<>(usedRoutes);
        Collections.sort(v);
        Collections.sort(u);
        for (int i = 0; i < rows; i++) {
            String vr = i < v.size() ? v.get(i) : "";
            String ur = i < u.size() ? u.get(i) : "";
            System.err.printf("%-20s | %-20s%n", vr, ur);
        }
        System.err.println("---------------------+----------------------");
    }
}
