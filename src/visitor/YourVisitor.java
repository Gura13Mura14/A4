package visitor;

import AST.ASTNode;
import AST.ClassDeclaration;
import AST.ClassMember;
import analyzer.ClassNameSemantic;
import analyzer.SemanticException;
import compiler.Pparser;

public class YourVisitor extends BaseVisitor {
    private final String currentFileName;

    public YourVisitor(String currentFileName) {
        //super(currentFileName);
        this.currentFileName = currentFileName;
    }

    @Override
    public ASTNode visitClassDeclaration(Pparser.ClassDeclarationContext ctx) {
        ASTNode modifier = ctx.modifier() != null ? (ASTNode) visit(ctx.modifier()) : null;
        String name = ctx.IDENTIFIER(0).getText();
        String parentOrInterface = null;

        if (ctx.EXTENDS() != null || ctx.IMPLEMENTS() != null) {
            parentOrInterface = ctx.IDENTIFIER(1).getText();
        }

        ClassDeclaration classDeclaration = new ClassDeclaration(modifier, name, parentOrInterface);


            if (ctx.classMember() != null) {
                for (Pparser.ClassMemberContext memberCtx : ctx.classMember()) {
                    ClassMember member = (ClassMember) visit(memberCtx); // ✅ صار آمن الآن
                    classDeclaration.addMember(member);
                }
            }



        // ✅ تحقق دلالي باستخدام ClassNameSemantic
        ClassNameSemantic semanticChecker = new ClassNameSemantic(); // استخدم نفس الكائن

        try {
            semanticChecker.analyze(
                    classDeclaration,
                    currentFileName,
                    ctx.start.getLine(),
                    ctx.start.getCharPositionInLine()
            );
        }catch (SemanticException e) {
            System.err.println(e.getMessage());
            semanticChecker.getClassNameSymbol().printSymbolTable(); // استدعاء الطباعة من كائن الـ symbol المفصول
            System.exit(1);
        }



        return classDeclaration;

    }}
