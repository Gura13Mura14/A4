package analyzer;

import AST.ClassDeclaration;
import symbol.ClassNameSymbol;
import symbol.SemanticSymbol;

public class ClassNameSemantic {

    private final ClassNameSymbol classNameSymbol = new ClassNameSymbol();

    /**
     * يتحقق من توافق اسم الكلاس مع اسم الملف.
     *
     * @param classDecl كائن الكلاس المصرح
     * @param fileName اسم الملف (مثل: add-product.component.ts)
     * @param line رقم السطر
     * @param column رقم العمود
     */
    public void analyze(ClassDeclaration classDecl, String fileName, int line, int column) {
        String className = classDecl.getName(); // مثلاً: EditProductComponent

        String cleanName = cleanFileName(fileName);
        String expectedSuffix = getExpectedSuffix(fileName);

        String expected = toPascalCase(cleanName) + expectedSuffix;

        if (!className.equals(expected)) {
            SemanticSymbol errorSymbol = new SemanticSymbol(
                    className,
                    "ClassName",
                    className,
                    line,
                    column,
                    "ClassNameMismatch"
            );
            classNameSymbol.addSymbol(errorSymbol);

            throw new SemanticException("❌ Semantic Error: Class name '" + className +
                    "' does not match expected name '" + expected +
                    "' based on file '" + fileName + "' at line " + line + ", column " + column);
        }

        // ✅ اسم الكلاس صحيح
        SemanticSymbol validSymbol = new SemanticSymbol(
                className,
                "ClassName",
                className,
                line,
                column,
                null
        );
        classNameSymbol.addSymbol(validSymbol);
    }

    // تحويل kebab-case إلى PascalCase + "Component"
    private String toPascalCase(String kebab) {
        StringBuilder result = new StringBuilder();
        for (String part : kebab.split("[-.]")) { // يدعم kebab-case واسماء مثل product.service
            if (!part.isEmpty()) {
                result.append(Character.toUpperCase(part.charAt(0)));
                result.append(part.substring(1));
            }
        }
        return result.toString(); // بدون إضافة "Component" تلقائياً
    }

    public ClassNameSymbol getClassNameSymbol() {
        return classNameSymbol;
    }

    private String cleanFileName(String fileName) {
        return fileName
                .toLowerCase()
                .replace(".component.ts", "")
                .replace(".service.ts", "")
                .replace(".model.ts", "")
                .replace(".ts", "");
    }

    private String getExpectedSuffix(String fileName) {
        if (fileName.endsWith(".component.ts")) {
            return "Component";
        } else if (fileName.endsWith(".service.ts")) {
            return "Service";
        } else if (fileName.endsWith(".model.ts")) {
            return ""; // غالباً ما يكون بدون لاحقة
        } else {
            return ""; // fallback
        }
    }
}
