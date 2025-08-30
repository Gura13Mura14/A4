import AST.ASTNode;
import AST.Program;
import AST.css.*;
import AST.*;
import compiler.*;

import org.antlr.v4.runtime.*;
import symbol.CssSymbol;
import symbol.CssSymbolTable;
import visitor.BaseVisitor;
import java.io.File;
import java.io.IOException;
import analyzer.*;
import visitor.YourVisitor;

import java.nio.charset.StandardCharsets;
import java.util.*;

import static org.antlr.v4.runtime.CharStreams.fromFileName;
import static setup.CodeGenRunner.run;

public class Main {

    static void printAST(File file)throws IOException {

        run();

        String source = file.getPath();
        CharStream cs = fromFileName(source);
        Llexer lexer = new Llexer(cs);
        CommonTokenStream token = new CommonTokenStream(lexer);
        Pparser parser = new Pparser(token);
        Pparser.ProgramContext tree = parser.program();

        if (parser.getNumberOfSyntaxErrors() > 0 || tree == null) {
            System.err.println("❌ Failed to parse: " + file.getName());
            return;
        }

        try {
            BaseVisitor visitor = new YourVisitor(file.getName()); // ✅ بدل BaseVisitor
            Program program = (Program) visitor.visit(tree);

            // ✅ تحليل الدلالات لملفات .ts فقط (وليس ملفات test)
            boolean isTestFile = file.getName().endsWith(".ts");
            if (!isTestFile) {
                for (ASTNode node : program.getBody()) {
                    ClassNameSemantic semantic1 = null;
                    if (node instanceof ClassDeclaration classDecl) {
                        // ✅ تمرير اسم الملف والتحقق
                        new ClassNameSemantic().analyze(
                                classDecl,
                                file.getName(), // مثل: add-product.component.ts
                                tree.getStart().getLine(),
                                tree.getStart().getCharPositionInLine()
                        );


                    }


                    // لو فيك تميّز ComponentDeclaration لحالها، أبقِ هاد التحليل أيضاً
                    if (node instanceof ComponentDeclaration component) {
                        new ComponentSemantic().analyze(
                                component,
                                tree.getStart().getLine(),
                                tree.getStart().getCharPositionInLine()
                        );
                    }
                }
            }

            System.out.println("✅ The Parser Output for " + file.getName() + " :");
            System.out.println(program.toGrammarString(0));

        }
        catch (SemanticException e) {
            System.err.println("❗️ Semantic Error in " + file.getName() + ": " + e.getMessage());
        } catch (NullPointerException e) {
            System.err.println("💥 Visitor failed due to null node in tree for: " + file.getName());
            e.printStackTrace();
        }
    }

    static void printHtmlAST(File file) throws IOException {
        String source = file.getPath();
        CharStream cs = fromFileName(source);
        Llexer lexer = new Llexer(cs);
        CommonTokenStream token = new CommonTokenStream(lexer);
        Pparser parser = new Pparser(token);
        Pparser.ProgramContext tree = parser.program();

        try {
            BaseVisitor visitor = new BaseVisitor();
            Program program = (Program) visitor.visit(tree);

            System.out.println("🌐 HTML AST Output for " + file.getName() + ":");
            System.out.println(program); // طباعة الـ AST

       //     HtmlGen generator = new HtmlGen();
       //     String generatedHtml = generator.generate(program.getBody()); // تم تعديلها لقبول List<ASTNode>
        //    System.setup.out.println("== ✅ Generated HTML from HtmlGen ==\n" + generatedHtml);

        } catch (Exception e) {
            System.err.println("❗ Error printing HTML AST: " + e.getMessage());
            e.printStackTrace();
        }

    }

    static void printCSSAST(File file) throws IOException {
        CharStream cs = CharStreams.fromPath(file.toPath(), StandardCharsets.UTF_8);

        Llexer lexer = new Llexer(cs);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        Pparser parser = new Pparser(tokens);
        Pparser.StylesheetContext tree = parser.stylesheet();

        if (parser.getNumberOfSyntaxErrors() > 0 || tree == null) {
            System.err.println("❌ Failed to parse CSS: " + file.getName());
            return;
        }

        try {
            BaseVisitor visitor = new BaseVisitor();
            Stylesheet stylesheet = (Stylesheet) visitor.visit(tree);

            System.out.println("✅ The CSS Parser Output for " + file.getName() + ":");
            System.out.println(stylesheet.toGrammarString(""));

           CssSymbolTable symbolTableBuilder = new CssSymbolTable();
           CssSymbol symbolTable = symbolTableBuilder.build(stylesheet);



            Set<String> components = Set.of(
                    ".product-detail",
                    " .app-container",
                    ".product-list",
                    ".app-product-list",
                    ".app-product-detail",
                    ".section-container",
                    ".section-title",
                    ".product-detail img",
                    ".product-detail h2",
                    ".product-detail p",
                    ".product-list ul",
                    ".product-list li",
                    ".product-list img",
                    ".product-list li :hover"
            );

            Set<String> knownClassNames = Set.of(
                    "product-detail",
                    "my-title",
                    "btn-primary",
                    "app-container",
                    "product-list",
                    "app-product-list",
                    "app-product-detail",
                    "section-container",
                    "section-title",
                    "product-detail img",
                    "product-detail h2",
                    "product-detail p",
                    "product-list ul",
                    "product-list li",
                    "product-list img",
                    "product-list li :hover"
            );

            Set<String> knownIds = Set.of(
                    "main-container",
                    "product-id"
            );
            CssSemantic analyzer = new CssSemantic(
                    components, knownClassNames, knownIds, symbolTable);

            analyzer.analyze(stylesheet);

            if (analyzer.hasSemanticError()) {
                System.out.println("📘 CSS Symbol Table for " + file.getName() + ":");
                symbolTable.printSymbolTable();
                System.exit(1); // إيقاف التنفيذ عند وجود خطأ
            }


         //   CssGen generator = new CssGen();
         //   String generatedCss = generator.generate(stylesheet); // تم تعديلها لقبول List<ASTNode>
         //   System.setup.out.println("== ✅ Generated CSS from CssGen ==\n" + generatedCss);


        } catch (NullPointerException e) {
            System.err.println("💥 Visitor failed due to null node in CSS: " + file.getName());
            e.printStackTrace();
        }
    }


    static void getTests(String path) throws IOException {
        File folder = new File(path);

        if (!folder.exists() || !folder.isDirectory()) {
            System.err.println("❌ Directory not found or is not a directory: " + folder.getAbsolutePath());
            return;
        }

        File[] files = folder.listFiles();

        if (files == null || files.length == 0) {
            System.err.println("📂 Directory is empty or inaccessible: " + folder.getAbsolutePath());
            return;
        }

        for (File file : files) {
            if (file.isDirectory()) {
                getTests(file.getPath());
            }else if (file.getName().endsWith(".ts")) {
               printAST(file);}
            else if (file.getName().endsWith(".css")) {
                printCSSAST(file);
            } else if (file.getName().endsWith(".html")) {
                printHtmlAST(file);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        getTests("C:\\Users\\LENOVO\\Downloads\\Telegram Desktop\\TheLastAngular-master\\src\\Test\\app");
    }
}
