package symbol;

public class RouterSymbol {
    private final String name;     // اسم الخاصية: routerLink
    private final String value;    // قيمة المسار
    private final int line;        // رقم السطر
    private final int column;      // رقم العمود
    private final String errorType; // نوع الخطأ (مثلاً: UndefinedRoute)

    public RouterSymbol(String name, String value, int line, int column, String errorType) {
        this.name = name;
        this.value = value;
        this.line = line;
        this.column = column;
        this.errorType = errorType;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    public String getErrorType() {
        return errorType;
    }

    @Override
    public String toString() {
        return "RouterSymbol{" +
                "name='" + name + '\'' +
                ", value='" + value + '\'' +
                ", line=" + line +
                ", column=" + column +
                ", errorType='" + errorType + '\'' +
                '}';
    }
}
