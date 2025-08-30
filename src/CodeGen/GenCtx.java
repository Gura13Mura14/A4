package CodeGen;

import java.util.*;

public class GenCtx {
    private final Map<String, Integer> counters = new HashMap<>();
    public final List<String> errors = new ArrayList<>();
    public String pageName = "page1";
    public boolean writeSeparateStateFile = false;
    public String stateRoot = "state";
    private int classDepth = 0;
    private final Deque<String> idSuffixStack = new ArrayDeque<>();

    // === NEW: سياق الكلاس ===
    private final Deque<String> classStack = new ArrayDeque<>();
    public void pushClass(String name) { if (name != null && !name.isBlank()) classStack.push(name); }
    public void popClass() { if (!classStack.isEmpty()) classStack.pop(); }
    public boolean inClass() { return !classStack.isEmpty(); }
    public String currentClass() { return classStack.isEmpty() ? null : classStack.peek(); }

    public String newId(String prefix) {
        int n = counters.getOrDefault(prefix, 0) + 1;
        counters.put(prefix, n);
        String suffixExpr = currentIdSuffix();
        if (suffixExpr.isEmpty()) {
            return prefix + "_" + n;
        } else {
            return prefix + "_" + n;
        }
    }



    public void addError(String msg) {
        errors.add(msg);
    }

    public void pushIdSuffix(String expr) {
        idSuffixStack.push(expr);
    }

    public void popIdSuffix() {
        if (!idSuffixStack.isEmpty()) idSuffixStack.pop();
    }

    public String currentIdSuffix() {
        return idSuffixStack.isEmpty() ? "" : idSuffixStack.peek();
    }
}
