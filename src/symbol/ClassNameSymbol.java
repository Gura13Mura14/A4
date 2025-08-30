package symbol;

import symbol.SemanticSymbol;
import java.util.ArrayList;
import java.util.List;

public class ClassNameSymbol {

    private final List<SemanticSymbol> symbolTable = new ArrayList<>();

    public void addSymbol(SemanticSymbol symbol) {
        symbolTable.add(symbol);
    }

    public List<SemanticSymbol> getSymbolTable() {
        return symbolTable;
    }

    public void printSymbolTable() {
        String format = "| %-20s | %-10s | %-30s | %-4s | %-6s | %-18s |%n";
        String line = "+----------------------+------------+--------------------------------+------+--------+--------------------+";

        System.out.println(line);
        System.out.printf(format, "Name", "Type", "Value", "Line", "Col", "ErrorType");
        System.out.println(line);

        for (SemanticSymbol symbol : symbolTable) {
            System.out.printf(format,
                    symbol.getName(),
                    symbol.getType(),
                    symbol.getValue(),
                    symbol.getLine(),
                    symbol.getColumn(),
                    (symbol.getErrorType() != null ? symbol.getErrorType() : "null")
            );
        }

        System.out.println(line);
    }
}
