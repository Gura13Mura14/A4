package visitor;

import AST.*;
import AST.css.*;
import AST.Expressions.*;
//import gen.src.antlr.AngularParserBaseVisitor;
import AST.html.*;
import AST.jasmine.*;
import analyzer.*;
import compiler.Pparser;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import compiler.PparserBaseVisitor;
import symbol.HtmlSymbol;
import symbol.SemanticSymbol;


import java.util.*;
//import src.src.antlr.AngularParserBaseVisitor;
//import src.antlr.AngularParserBaseVisitor;
import org.antlr.v4.runtime.tree.TerminalNode;
public class BaseVisitor extends PparserBaseVisitor {
    public static final List<SemanticSymbol> symbolTable = new ArrayList<>();



    @Override
    public Program visitProgram(Pparser.ProgramContext ctx) {
        Program program = new Program();
        for (ParseTree child : ctx.children) {
            ASTNode node = (ASTNode) visit(child);
            if (node != null) {
                program.addElement(node);
            }
        }
        return program;
    }
    public ASTNode visitImportStatement(Pparser.ImportStatementContext ctx) {
        ImportStatement importStatement = new ImportStatement();
        // Set the source module
        if (ctx.String() != null) {
            importStatement.setSource(ctx.String().getText().replace("\"", ""));
        }
        // Handle the different types of imports
        if (ctx.IDENTIFIER() != null) {
            // Default import
            importStatement.setDefaultImport(ctx.IDENTIFIER().getText());
        } else if (ctx.STAR() != null && ctx.AS() != null && ctx.IDENTIFIER() != null) {
            // Wildcard import
            ImportSpecifier.Specifier wildcardSpecifier = new ImportSpecifier.Specifier("*",ctx.IDENTIFIER().getText());
            importStatement.setWildcardImport(wildcardSpecifier);
        } else if (ctx.importSpecifier() != null) {
            // Named imports
            ImportSpecifier namedSpecifier = (ImportSpecifier) visit(ctx.importSpecifier());
            importStatement.getNamedImports().add(namedSpecifier);
        }

        return importStatement;
    }

    public ASTNode visitImportSpecifier(Pparser.ImportSpecifierContext ctx) {
        ImportSpecifier importSpecifier = new ImportSpecifier();

        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            String id = ctx.IDENTIFIER(i).getText();
            String alias = null;

            // Check if the current identifier has an alias by inspecting the next token
            if (i + 1 < ctx.IDENTIFIER().size() && ctx.getChild(i * 2 + 1).getText().equals("as")) {
                alias = ctx.IDENTIFIER(i + 1).getText();
                i++; // Skip the alias identifier
            }
            // Add each specifier with its alias (if any)
            importSpecifier.addSpecifier(id, alias);
        }

        return importSpecifier;
    }


    public ASTNode visitComponentDeclaration(Pparser.ComponentDeclarationContext ctx) {
        ComponentDeclaration component = new ComponentDeclaration();

        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);

            if (child instanceof Pparser.SelectorContext) {
                component.setSelector((Selector) visit(child));
            } else if (child instanceof Pparser.StandaloneContext) {
                component.setStandalone((Standalone) visit(child));
            } else if (child instanceof Pparser.ImportsContext) {
                component.setImports((Imports) visit(child));
            }

            if (child instanceof Pparser.UrlContext) {
                String text = child.getText();
                if (text.startsWith("templateUrl") || text.startsWith("templateUrls")) {
                    component.setTemplateUrl((Url) visit(child));
                } else if (text.startsWith("styleUrl") || text.startsWith("styleUrls")) {
                    component.setStyleUrl((Url) visit(child));
                }
            }
        }
        ComponentSemantic semanticAnalyzer = new ComponentSemantic();
        try {
            semanticAnalyzer.analyze(component, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
        } catch (SemanticException e) {
            System.err.println(e.getMessage());



            for (SemanticSymbol symbol : semanticAnalyzer.getSymbolTable()) {
                System.out.println(symbol);


            }
            semanticAnalyzer.printSymbolTableAsTable(semanticAnalyzer.getSymbolTable());
            System.exit(1);
        }


        SelectorSemantic selectorSemantic = new SelectorSemantic();
        try {
            selectorSemantic.analyze(component, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
        } catch (SemanticException e) {
            System.err.println(e.getMessage());
            System.exit(1);

        }


        return component;
    }


    public ASTNode visitSelector(Pparser.SelectorContext ctx) {
        return new Selector(ctx.String().getText().replace("\"", ""));
    }

    public ASTNode visitStandalone(Pparser.StandaloneContext ctx) {
        return new Standalone(Boolean.parseBoolean(ctx.Boolean().getText()));
    }


    public ASTNode visitUrl(Pparser.UrlContext ctx) {
        return new Url(ctx.String().getText().replace("\"", ""));
    }

    public ASTNode visitImports(Pparser.ImportsContext ctx) {
        Imports imports= new Imports();

        for (TerminalNode identifier : ctx.IDENTIFIER()) {
            imports.addChild(identifier.getText());
        }
        return imports;
    }

    @Override
    public ASTNode visitFunctionDeclaration(Pparser.FunctionDeclarationContext ctx) {
        String name = null;
        String returnType = null;
        Block block = null;

        // Extract function name if present
        if (ctx.IDENTIFIER(0) != null) {
            name = ctx.IDENTIFIER(0).getText();
        }

        // Extract parameters
        ParameterList parameters = (ParameterList) visit(ctx.parameterList());

        // Extract return type if present
        if (ctx.COLON() != null && ctx.IDENTIFIER(1) != null) {
            returnType = ctx.IDENTIFIER(1).getText();
        }

        // Visit block
        if (ctx.block() != null) {
            block = (Block) visit(ctx.block());
        }

        FunctionDeclaration functionDeclaration = new FunctionDeclaration(name, parameters, returnType, block);



        return functionDeclaration;
    }

    public ASTNode visitBlock(Pparser.BlockContext ctx) {
        Block block = new Block();

        if (ctx.statement() != null) {
            for (Pparser.StatementContext stmtCtx : ctx.statement()) {
                ASTNode statement = (ASTNode) visit(stmtCtx);
                if (statement instanceof Statement) {
                    block.addStatement((Statement) statement);
                }
            }
        }

        if (ctx.returnStatement() != null) {
            ReturnStatement returnStmt = (ReturnStatement) visit(ctx.returnStatement());
            block.setReturnStatement(returnStmt);
        }

        Pparser.VariableDeclarationContext varCtx = ctx.variableDeclaration();
        if (varCtx != null) {
            ASTNode varDecl = (ASTNode) visit(varCtx);
            if (varDecl instanceof Statement) {
                block.addStatement((Statement) varDecl);
            }
        }


        return block;
    }

    public ASTNode visitParameterList(Pparser.ParameterListContext ctx) {
        // Create a new ParameterList instance
        ParameterList parameterList = new ParameterList();

        // Visit each parameter and add to the parameter list
        if (ctx.parameter() != null) {
            for (Pparser.ParameterContext paramCtx : ctx.parameter()) {
                Parameter parameter = (Parameter) visit(paramCtx); // Visit each parameter
                parameterList.addParameter(parameter); // Add to the list
            }
        }

        return parameterList;
    }
    public ASTNode visitParameter(Pparser.ParameterContext ctx) {
        // Create a Parameter with the name from the context
        String paramName = ctx.IDENTIFIER(0).getText();
        return new Parameter(paramName, null);
    }

    @Override
    public ASTNode visitMethodDeclaration(Pparser.MethodDeclarationContext ctx) {
        String name ;
        Modifier modifier = ctx.modifier() != null ? (Modifier) visit(ctx.modifier()) : null;
        ParameterList parameterList = (ParameterList) visit(ctx.parameterList());
        String returnType = ctx.IDENTIFIER(1) != null ? ctx.IDENTIFIER(1).getText() : null;
        boolean isOptional = ctx.ONEOR() != null;
        boolean isUndefined = ctx.Undefined() != null;
        Block block = (Block) visit(ctx.block());





        // إذا وُجد modifier، أنشئ الكائن مباشرة
        if (ctx.modifier() != null) {
            modifier = new Modifier(ctx.modifier().getText());
        }

        // === الحالة الأولى ===
        if (ctx.block() != null) {
            name = ctx.IDENTIFIER(0).getText();
            parameterList = (ParameterList) visit(ctx.parameterList());

            if (ctx.COLON() != null) {
                if (ctx.IDENTIFIER().size() > 1) {
                    returnType = ctx.IDENTIFIER(1).getText();
                }

                if (ctx.ONEOR() != null) {
                    isOptional = true;
                }

                if (ctx.Undefined() != null) {
                    isUndefined = true;
                }
            }

            block = (Block) visit(ctx.block());
        }

        // === الحالة الثانية ===
        else {
            name = ctx.IDENTIFIER(0).getText();
            parameterList = (ParameterList) visit(ctx.parameterList());

            for (ParseTree child : ctx.children) {
                if (child instanceof Pparser.BlockContext) {
                    block = (Block) visit(child);
                    break;
                }
            }
        }

        return new MethodDeclaration(name, modifier, parameterList, returnType, block, isOptional, isUndefined);
    }

    @Override
    public ASTNode visitArrowMethod(Pparser.ArrowMethodContext ctx) {
        Modifier modifier = null;
        String name = null;
        ParameterList parameters = new ParameterList();
        String returnType = null;
        Block block = new Block();
        boolean isAsync = false;


        // === 1. Detect if it's the async form ===
        if (ctx.ASYNC() != null) {
            modifier = new Modifier("async");
            isAsync = true;
        }

        // === 2. Detect modifier (only valid in first alternative)
        else if (ctx.modifier() != null) {
            modifier = new Modifier(ctx.modifier().getText());
        }

        // === 3. Handle name if present ===
        if (ctx.IDENTIFIER() != null && !ctx.IDENTIFIER().isEmpty()) {
            if (ctx.parameterList() != null) {
                // This means: modifier? IDENTIFIER? parameterList ...
                name = ctx.IDENTIFIER(0).getText();
            } else if (!isAsync && ctx.LPAREN() != null) {
                // احتمال نكون في الفرع الثاني و المعاملات هي identifiers داخل ()
                for (TerminalNode id : ctx.IDENTIFIER()) {
                    parameters.addParameter(new Parameter(id.getText(), null));
                }
            }
        }

        // === 4. Handle parameterList if used ===
        if (ctx.parameterList() != null) {
            parameters = (ParameterList) visit(ctx.parameterList());
        } else if (ctx.LPAREN() != null && ctx.RPAREN() != null && (ctx.IDENTIFIER() == null || ctx.IDENTIFIER().isEmpty())) {
            parameters = new ParameterList(); // () بدون معاملات
        }

        // === 5. Return type, only in first alternative
        if (ctx.COLON() != null && ctx.IDENTIFIER().size() > 1 && ctx.parameterList() != null) {
            returnType = ctx.IDENTIFIER(1).getText();
        }

        // === 6. Block or Statement* body ===
        if (ctx.block() != null) {
            block = (Block) visit(ctx.block());
        } else if (ctx.statement() != null && !ctx.statement().isEmpty()) {
            for (Pparser.StatementContext stmtCtx : ctx.statement()) {
                Statement stmt = (Statement) visit(stmtCtx);
                block.addStatement(stmt);
            }
        }

        // === 7. Build the node ===
        ArrowMethod arrow = new ArrowMethod(modifier, name, parameters, returnType);
        arrow.setHasArrow(ctx.ARROW() != null);
        arrow.setBlock(block);

        return arrow;
    }

    public ASTNode visitModifier(Pparser.ModifierContext ctx) {
        if (ctx.PUBLIC() != null) {
            return new Modifier("PUBLIC");
        } else if (ctx.PRIVATE() != null) {
            return new Modifier("PRIVATE");
        } else if (ctx.PROTECTED() != null) {
            return new Modifier("PROTECTED");
        } else if (ctx.READONLY() != null) {
            return new Modifier("READONLY");
        } else if (ctx.STATIC() != null) {
            return new Modifier("STATIC");
        } else if (ctx.ABSTRACT() != null) {
            return new Modifier("ABSTRACT");
        } else if (ctx.FINAL() != null) {
            return new Modifier("FINAL");
        } else if (ctx.ASYNC() != null) {
            return new Modifier("async");
        } else if (ctx.EXPORT() != null) {
            return new Modifier("EXPORT");
        }
        return null;
    }




    public ASTNode visitClassMember(Pparser.ClassMemberContext ctx) {
        if (ctx.inputDeclaration() != null) {
            return new ClassMember((ASTNode)visit(ctx.inputDeclaration()));
        } else if (ctx.outputDeclaration() != null) {
            return new ClassMember((ASTNode)visit(ctx.outputDeclaration()));
        } if (ctx.methodDeclaration() != null) {
            MethodDeclaration method = (MethodDeclaration) visit(ctx.methodDeclaration());
            return new ClassMember(method);
        } else if (ctx.propertyDeclaration() != null) {
            return new ClassMember((ASTNode)visit(ctx.propertyDeclaration()));
        } else if (ctx.variableDeclaration() != null) {
            return new ClassMember((ASTNode)visit(ctx.variableDeclaration()));
        } else if (ctx.objectDecleration() != null) {
            return new ClassMember((ASTNode)visit(ctx.objectDecleration()));
        } else if (ctx.constructorDecleration() != null) {
            return new ClassMember((ASTNode)visit(ctx.constructorDecleration()));
        } else if (ctx.ngOn() != null) {
            return new ClassMember((ASTNode)visit(ctx.ngOn()));
        }
        return null;
    }
    public ASTNode visitNgOn(Pparser.NgOnContext ctx) {
        // Determine the type (NGONINIT or NGONCHANGES)
        String type = ctx.NGONINIT() != null ? ctx.NGONINIT().getText() : ctx.NGONCHANGES().getText();

        // Extract and process parameters
        ParameterList parameters = (ParameterList) visit(ctx.parameterList());

        // Determine the return type if specified
        String returnType = ctx.COLON() != null && ctx.IDENTIFIER() != null ? ctx.IDENTIFIER().getText() : null;

        // Visit the block
        Block block = ctx.block() != null ? (Block) visit(ctx.block()) : null;

        // Create and populate the NgOn node
        NgOn ngOn = new NgOn(type,parameters, returnType, block);



        return ngOn;
    }


    @Override
    public ASTNode visitReturnStatement(Pparser.ReturnStatementContext ctx) {
        ASTNode expression = null;

        // حالة: return (expressionStatement)
        if (ctx.expressionStatement() != null) {
            expression = (ASTNode) visit(ctx.expressionStatement());
        }

        // حالة: return expression
        else if (ctx.expression() != null) {
            expression = (ASTNode) visit(ctx.expression());
        }

        return new ReturnStatement(expression);
    }


    @Override
    public ASTNode visitCallingMethod(Pparser.CallingMethodContext ctx) {
        // 1. اسم الدالة
        String methodName = null;

        if (ctx.IDENTIFIER() != null && !ctx.IDENTIFIER().isEmpty()) {
            methodName = ctx.IDENTIFIER(0).getText();
        } else if (ctx.CATCH() != null) {
            methodName = ctx.CATCH().getText();
        }

        // دعم حالة A IDENTIFIER
        if (ctx.A() != null && ctx.IDENTIFIER().size() > 0) {
            methodName = "A " + ctx.IDENTIFIER(0).getText();
        }

        CallingMethod method = new CallingMethod(methodName);

        // 2. المعاملات + spread arguments
        if (ctx.expression() != null && !ctx.expression().isEmpty()) {
            for (int i = 0; i < ctx.expression().size(); i++) {
                ASTNode expr = (ASTNode) visit(ctx.expression(i));

                // هنا لازم نعرف إذا هذا expr مربوط بالانتشار {...expr}
                // حسب القاعدة، إذا كان عندنا {...expr} راح يكون DOT DOT DOT بين الأقواس

                // للأسف ANTLR لا يعطيك الـ token سهلاً في هذا السياق فممكن نحتاج تتبع من الـ tokens،
                // بس لنفترض عندنا علامة خاصة (مثلاً ctx.DOT() == 3 مع lcurry... ) في حالتنا السابقة
                // لذلك هنا إذا عرفت من سياق parser راح تضيف هنا المنطق

                // لكن إذا ما عندك هالعلامة، فقط أضف expr كمعامل عادي:
                method.addArgument(expr);
            }
        }

        // 3. chained calls
        List<TerminalNode> dots = ctx.DOT();
        int dotCount = dots != null ? dots.size() : 0;

        for (int i = 0; i < dotCount; i++) {
            if (ctx.callingMethod(i) != null) {
                method.addChainedCall(visit(ctx.callingMethod(i)));
            } else if (ctx.IDENTIFIER().size() > i + 1) { // بعد اسم الدالة الأساسي
                method.addChainedCall(ctx.IDENTIFIER(i + 1).getText());
            } else if (ctx.dataStructure(i) != null) {
                method.addChainedCall(visit(ctx.dataStructure(i)));
            }
        }

        return method;
    }


    public ASTNode visitDataStructure(Pparser.DataStructureContext ctx) {
        if (ctx.list() != null) {
            return new DataStructure((ASTNode) visit(ctx.list()));
        }
        if (ctx.map() != null) {
            return new DataStructure((ASTNode) visit(ctx.map()));
        }
        return null; // Shouldn't occur if the grammar is correctly enforced
    }

    public ASTNode visitItemsStructures(Pparser.ItemsStructuresContext ctx) {
        if (ctx.literal() != null) {
            return new ItemsStructures((ASTNode) visit(ctx.literal()));
        }
        if (ctx.IDENTIFIER() != null) {
            return new ItemsStructures(ctx.IDENTIFIER().getText());
        }
        if (ctx.list() != null) {
            return new ItemsStructures((ASTNode) visit(ctx.list()));
        }
        if (ctx.map() != null) {
            return new ItemsStructures((ASTNode) visit(ctx.map()));
        }
        if (ctx.callingMethod() != null) {
            return new ItemsStructures((ASTNode) visit(ctx.callingMethod()));
        }
        return null;
    }


    @Override
    public ASTNode visitMap(Pparser.MapContext ctx) {
        MapStructure map = new MapStructure();

        if (ctx.itemsStructures().size() % 2 == 0) {
            for (int i = 0; i < ctx.itemsStructures().size(); i += 2) {
                ItemsStructures key = (ItemsStructures) visit(ctx.itemsStructures(i));
                ItemsStructures value = (ItemsStructures) visit(ctx.itemsStructures(i + 1));
                map.addEntry(key, value);
            }
        }


        return map;
    }

    public ASTNode visitList(Pparser.ListContext ctx) {
        ListStructure list = new ListStructure();

        if (ctx.itemsStructures() != null) {
            for (Pparser.ItemsStructuresContext itemCtx : ctx.itemsStructures()) {
                list.addItem((ItemsStructures) visit(itemCtx));
            }
        }

        return list;
    }

    public ASTNode visitOperator(Pparser.OperatorContext ctx) {
        if (ctx.EQUAL() != null) return new Operator("=");
        if (ctx.getChild(0) != ctx.PLUS()&&ctx.getChild(1) == ctx.EQUAL()) return new Operator("+=");
        if (ctx.getChild(0) != ctx.MINUS()&&ctx.getChild(1) == ctx.EQUAL()) return new Operator("-=");
        if (ctx.MINUS() != null) return new Operator("-");
        if (ctx.STAR() != null) return new Operator("*");
        if (ctx.DIVIDE() != null) return new Operator("/");
        if (ctx.PLUS() != null) return new Operator("+");
        if (ctx.MINUS() != null) return new Operator("-");
        return null;
    }

    public ASTNode visitCompersion(Pparser.CompersionContext ctx) {
        if (ctx.GREATER_THAN() != null) return new Comparison(">");
        if (ctx.LESS_THAN() != null) return new Comparison("<");
        if (ctx.GREATER_THAN_OR_EQUAL() != null) return new Comparison(">=");
        if (ctx.LESS_THAN_OR_EQUAL() != null) return new Comparison("<=");
        if (ctx.NOT_EQUAL() != null) return new Comparison("!=");
        if (ctx.EQUAL_TO() != null) return new Comparison("==");
        if (ctx.AND() != null) return new Comparison("&&");
        if (ctx.OR() != null) return new Comparison("||");
        if (ctx.EQUAL_TO3() != null) return new Comparison("===");
        if (ctx.NOT_EQUAL2() != null) return new Comparison("!==");
        return null;
    }

/*    @Override
    public ASTNode visitJasmineStatement(AngularParser.JasmineStatementContext ctx) {
        return null;
    }*/

    public ASTNode visitIfStatement(Pparser.IfStatementContext ctx) {
        if (ctx.shortIf() != null) {
            // Handle arrow method
            return (ASTNode) visit(ctx.shortIf());
        }
        if (ctx.arrowIf() != null) {
            // Handle arrow method
            return (ASTNode) visit(ctx.arrowIf());
        }
        // Visit the expression (condition) and block
        ASTNode condition = (ASTNode) visit(ctx.expression());
        Block block = (Block) visit(ctx.block());

        // Create the IfStatement with condition and block
        IfStatement ifStatement = new IfStatement(condition, block);

        // Visit any else-if statements and add them
        for (Pparser.ElseIfStatmentContext elseIfCtx : ctx.elseIfStatment()) {
            ElseIfStatement elseIfStatement = (ElseIfStatement) visit(elseIfCtx);
            ifStatement.addElseIfStatement(elseIfStatement);
        }

        // Visit the else statement if it exists
        if (ctx.elseStatment() != null) {
            ElseStatement elseStatement = (ElseStatement) visit(ctx.elseStatment());
            ifStatement.setElseStatement(elseStatement);
        }

        return ifStatement;
    }


    public ASTNode visitElseIfStatment(Pparser.ElseIfStatmentContext ctx) {
        // Visit the expression and block inside the elseif statement
        ASTNode condition = (ASTNode) visit(ctx.expression());
        Block block = (Block) visit(ctx.block());

        // Return a new ElseIfStatement with the condition and block
        return new ElseIfStatement(condition, block);
    }


    public ASTNode visitElseStatment(Pparser.ElseStatmentContext ctx) {
        Block block = (Block) visit(ctx.block());

        // Return a new ElseStatement with the block
        return new ElseStatement(block);
    }

    public ASTNode visitShortIf(Pparser.ShortIfContext ctx) {
        // Visit the expression and statement parts of the short if
        ASTNode expression = (ASTNode) visit(ctx.expression());
        Statement statement = (Statement) visit(ctx.statement());

        // Create the ShortIf AST node
        ShortIf shortIf = new ShortIf(expression, statement);

        // Visit any short else if blocks
        for (Pparser.ShortElseIfContext shortElseIfCtx : ctx.shortElseIf()) {
            ShortElseIf shortElseIf = (ShortElseIf) visit(shortElseIfCtx);
            shortIf.addShortElseIf(shortElseIf);
        }

        // Visit the short else block
        ShortElse shortElse = (ShortElse) visit(ctx.shortelse());
        shortIf.setShortElse(shortElse);

        return shortIf;
    }


    public ASTNode visitShortElseIf(Pparser.ShortElseIfContext ctx) {
        // Visit the expression and statement parts of short else if
        Expression expression = (Expression) visit(ctx.expression());
        Statement statement = (Statement) visit(ctx.statement());
        return new ShortElseIf(expression, statement);
    }

    public ASTNode visitShortelse(Pparser.ShortelseContext ctx) {

        // Visit the statement inside the short else and return it
        Statement statement = (Statement) visit(ctx.statement());
        return new ShortElse(statement);


    }

    @Override
    public ASTNode visitArrowIf(Pparser.ArrowIfContext ctx) {
        ASTNode condNode = (ASTNode) visit(ctx.expression(0));
        if (!(condNode instanceof Expression)) {
            throw new RuntimeException("Expected Expression as condition, but got: " + condNode.getClass().getSimpleName());
        }
        Expression condition = (Expression) condNode;

        ASTNode result = null;

        if (ctx.expression().size() == 2 && ctx.block() == null) {
            ASTNode resultNode = (ASTNode) visit(ctx.expression(1));
            if (!(resultNode instanceof Expression)) {
                throw new RuntimeException("Expected Expression as result, but got: " + resultNode.getClass().getSimpleName());
            }
            result = (Expression) resultNode;
        }
        else if (ctx.block() != null) {
            result = (Block) visit(ctx.block());
        }
        else if (ctx.expression().size() == 2) {
            ASTNode resultNode = (ASTNode) visit(ctx.expression(1));
            if (!(resultNode instanceof Expression)) {
                throw new RuntimeException("Expected Expression as result, but got: " + resultNode.getClass().getSimpleName());
            }
            result = (Expression) resultNode;
        }

        return new ArrowIf(condition, result);
    }

    public ASTNode visitForStatement(Pparser.ForStatementContext ctx) {
        // Visit the components of the for-statement
        ASTNode initializer = ctx.variableDeclaration() != null
                ? (ASTNode) visit(ctx.variableDeclaration())
                : ctx.expression(0) != null
                ? (ASTNode) visit(ctx.expression(0))
                : null;

        ASTNode condition = ctx.expression(1) != null ? (ASTNode) visit(ctx.expression(1)) : null;
        ASTNode increment = ctx.expression(2) != null ? (ASTNode) visit(ctx.expression(2)) : null;
        Block block = (Block) visit(ctx.block());

        // Create and return a ForStatement node
        return new ForStatement(initializer, condition, increment, block);
    }


    public ASTNode visitWhileStatement(Pparser.WhileStatementContext ctx) {
        // Visit the condition (expression) and the block
        ASTNode condition = (ASTNode) visit(ctx.expression());
        Block block = (Block) visit(ctx.block());

        // Create and return a WhileStatement node
        return new WhileStatement(condition, block);
    }
    public ASTNode visitObjectLiteral(Pparser.ObjectLiteralContext ctx) {
        ObjectLiteral objectLiteral = new ObjectLiteral();

        // Visit each property in the object literal
        for (Pparser.PropertyContext propertyCtx : ctx.property()) {
            Property property = (Property) visit(propertyCtx);
            objectLiteral.addProperty(property);
        }

        return objectLiteral;
    }


    public ASTNode visitLiteral(Pparser.LiteralContext ctx) {
        // Handle signed integers
        if (ctx.Integer() != null) {
            String sign = ctx.PLUS() != null ? "+" : ctx.MINUS() != null ? "-" : "";
            return new Literal(sign + ctx.Integer().getText(), "Integer");
        }

        // Handle signed floats
        if (ctx.Float() != null) {
            String sign = ctx.PLUS() != null ? "+" : ctx.MINUS() != null ? "-" : "";
            return new Literal(sign + ctx.Float().getText(), "Float");
        }

        // Handle strings
        if (ctx.String() != null) {
            return new Literal(ctx.String().getText(), "String");
        }

        // Handle booleans
        if (ctx.Boolean() != null) {
            return new Literal(Boolean.valueOf(ctx.Boolean().getText()), "Boolean");
        }

        // Handle null
        if (ctx.Null() != null) {
            return new Literal(null, "Null");
        }

        // Handle undefined
        if (ctx.Undefined() != null) {
            return new Literal("undefined", "Undefined");
        }

        // Handle 'this'
        if (ctx.THIS() != null) {
            return new Literal("this", "This");
        }

        return null; // Default case (should not be reached)
    }

    public ASTNode visitStatement(Pparser.StatementContext ctx) {
        if (ctx.expressionStatement() != null) {
            return (ASTNode) visit(ctx.expressionStatement()); // لا تغلف ب Statement مرة ثانية
        }
        if (ctx.variableDeclaration() != null) {
            return new Statement((ASTNode) visit(ctx.variableDeclaration()));
        } else if (ctx.objectDecleration() != null) {
            return new Statement((ASTNode)visit(ctx.objectDecleration()));
        } else if (ctx.ifStatement() != null) {
            return new Statement((ASTNode)visit(ctx.ifStatement()));
        } else if (ctx.forStatement() != null) {
            return new Statement((ASTNode)visit(ctx.forStatement()));
        } else if (ctx.whileStatement() != null) {
            return new Statement((ASTNode)visit(ctx.whileStatement()));
        } else if (ctx.jasmineStatement() !=null) {
            return new Statement((ASTNode) visit(ctx.jasmineStatement()));
        } else if (ctx.expressionStatement() != null) {
            return new Statement((ASTNode)visit(ctx.expressionStatement()));
        }
        return new Statement(null);
    }
    public ASTNode visitObjectDecleration(Pparser.ObjectDeclerationContext ctx) {
        // Visit property or object name (could be a Property or ObjectName)
        ASTNode propertyOrObjectName =(ASTNode) visit(ctx.property() != null ? ctx.property() : ctx.objectName());

        // Visit object initialization
        ObjectInit objectInit = (ObjectInit) visit(ctx.objectInit());



        return new ObjectDeclaration(propertyOrObjectName, objectInit);
    }

    public ASTNode visitObjectName(Pparser.ObjectNameContext ctx) {
        String name = ctx.IDENTIFIER().getText(); // اسم الكائن

        ObjectType type = null;
        if (ctx.objectType() != null) {
            type = (ObjectType) visit(ctx.objectType());
        }

        Modifier modifier = null;
        if (ctx.modifier() != null) {
            modifier = (Modifier) visit(ctx.modifier());
        }

        return new ObjectName(modifier, name, type);
    }

    public ASTNode visitObjectInit(Pparser.ObjectInitContext ctx) {
        String className = ctx.IDENTIFIER().getText(); // Get the class name (IDENTIFIER)
        ObjectType objectType = null;

        // If objectType exists, visit and parse it
        if (ctx.objectType() != null) {
            objectType = (ObjectType) visit(ctx.objectType());
        }

        // Create ObjectInit instance
        ObjectInit objectInit = new ObjectInit(className, objectType);

        // Visit and add arguments (expressions) if present
        if (ctx.expression() != null) {
            for (Pparser.ExpressionContext exprCtx : ctx.expression()) {
                objectInit.addArgument((ASTNode) visit(exprCtx));
            }
        }

        return objectInit;
    }

    public ASTNode visitObjectType(Pparser.ObjectTypeContext ctx) {
        ObjectType objectType = new ObjectType();

        // Iterate through each IDENTIFIER and optional list
        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            String identifier = ctx.IDENTIFIER(i).getText();

            // Check if a list is present for this identifier
            ASTNode list = null;
            if (ctx.list(i) != null) {
                list = (ASTNode) visit(ctx.list(i));
            }

            objectType.addType(identifier, list);
        }

        return objectType;
    }
    public Object visitConstructorDecleration(Pparser.ConstructorDeclerationContext ctx) {

        ParameterList parameters = (ParameterList) visit(ctx.parameterList());
        // Visit the block
        Block block = ctx.block() != null ? (Block) visit(ctx.block()) : null;

        // Create and populate the ConstructorDeclaration node
        ConstructorDeclaration constructorDeclaration = new ConstructorDeclaration(parameters,block);


        return constructorDeclaration;


    }

    public ASTNode visitInputDeclaration(Pparser.InputDeclarationContext ctx) {
        Literal literal = null;
        if (ctx.literal() != null) {
            literal = (Literal) visit(ctx.literal());
        }

        Property property = null;
        if (ctx.property() != null) {
            property = (Property) visit(ctx.property());

            // ✅ تحقق من تكرار أسماء @Input
            String name = property.getName();
            int line = ctx.getStart().getLine();
            int column = ctx.getStart().getCharPositionInLine();
        }

        return new InputDeclaration(literal, property);
    }


    public ASTNode visitOutputDeclaration(Pparser.OutputDeclarationContext ctx) {
        // Extract the optional literal (expression)
        Literal literal = ctx.literal() != null ? (Literal) visit(ctx.literal()) : null;

        // Extract the object declaration
        ObjectDeclaration objectDeclaration = (ObjectDeclaration) visit(ctx.objectDecleration());

        return new OutputDeclaration(literal, objectDeclaration);
    }



    public ASTNode visitVariableDeclaration(Pparser.VariableDeclarationContext ctx) {
        String modifier = null;
        String type = null;
        String name = ctx.IDENTIFIER(0).getText();
        ASTNode expression = null;    // for COLON expression (type annotation)
        ASTNode initialValue = null;  // for EQUAL expression (initial value)
        String alias = null;

        // Modifier
        if (ctx.modifier() != null) {
            modifier = ctx.modifier().getText();
        }

        // Type
        if (ctx.type() != null) {
            type = ctx.type().getText();
        }

        // Expressions list
        int exprCount = ctx.expression().size();

        if (exprCount == 1) {
            // Only one expression - could be either COLON expression OR EQUAL expression
            // Based on tokens we check if COLON exists:
            if (ctx.COLON() != null) {
                expression = (ASTNode) visit(ctx.expression(0));  // type annotation
            } else if (ctx.EQUAL() != null) {
                initialValue = (ASTNode) visit(ctx.expression(0)); // initial value
            }
        } else if (exprCount == 2) {
            // Both expressions exist
            expression = (ASTNode) visit(ctx.expression(0));    // COLON expression (type annotation)
            initialValue = (ASTNode) visit(ctx.expression(1));  // EQUAL expression (initial value)
        }

        // Alias
        if (ctx.AS() != null) {
            alias = ctx.IDENTIFIER(1).getText();
        }

        return new VariableDeclaration(modifier, type, name, expression, initialValue, alias);
    }


    public ASTNode visitType(Pparser.TypeContext ctx) {

        String typeText = ctx.getText();
        return new Type(typeText);
    }

    public ASTNode visitPropertyDeclaration(Pparser.PropertyDeclarationContext ctx) {
        // Parse the modifier if present
        Modifier modifier = ctx.modifier() != null ? (Modifier) visit(ctx.modifier()) : null;

        // Visit the property
        Property property = (Property) visit(ctx.property());

        // Visit the assigned value if present
        ASTNode value = ctx.expression() != null ?(ASTNode) visit(ctx.expression()) : null;
        String type=ctx.getText();
        // Create and return the PropertyDeclaration AST node
        return new PropertyDeclaration(modifier, property, value,type);
    }


    public ASTNode visitProperty(Pparser.PropertyContext ctx) {
        if (ctx.imports() != null) {
            Imports imports = (Imports) visit(ctx.imports());
            return new Property("imports", imports);
        }

        String name = ctx.IDENTIFIER().getText();
        ASTNode value =(ASTNode) visit(ctx.expression());

        return new Property(name, value);
    }
    @Override
    public ASTNode visitScriptBlock(Pparser.ScriptBlockContext ctx) {
        Program program = new Program();

        // ctx.tsStatement() يرجع قائمة جمل TypeScript داخل scriptBlock
        for (Pparser.TsStatementContext tsStmtCtx : ctx.tsStatement()) {
            ASTNode node = (ASTNode) visit(tsStmtCtx);  // زور كل جملة TypeScript
            if (node != null) {
                program.addElement(node);
            }
        }

        return program;
    }

    //expression
    public Object visitExpressionList(Pparser.ExpressionListContext ctx) {
        ASTNode expression = (ASTNode) visit(ctx.expression());
        ListStructure list = (ListStructure) visit(ctx.list());
        return new ExpressionList(expression, list);
    }

    @Override
    public ASTNode visitObjectLiteralExpression(Pparser.ObjectLiteralExpressionContext ctx) {
        return new ExistingExpression((ASTNode) visit(ctx.objectLiteral())).expression;
    }

    @Override
    public ASTNode visitObjectDeclarationExpression(Pparser.ObjectDeclarationExpressionContext ctx) {
        return new ExistingExpression((ASTNode) visit(ctx.objectDecleration())).expression;
    }

    @Override
    public ASTNode visitObjectNameExpression(Pparser.ObjectNameExpressionContext ctx) {
        return new ExistingExpression((ASTNode) visit(ctx.objectName())).expression;
    }

    @Override
    public ASTNode visitArrowMethodExpression(Pparser.ArrowMethodExpressionContext ctx) {
        return new ExistingExpression((ASTNode) visit(ctx.arrowMethod())).expression;
    }

    @Override
    public Object visitAssignmentExpression(Pparser.AssignmentExpressionContext ctx) {
        ASTNode left = (ASTNode) visit(ctx.expression());
        ASTNode right = ctx.literal() != null ? (ASTNode) visit(ctx.literal()) : (ASTNode) visit(ctx.dataStructure());
        return new AssignmentExpression(left, right);
    }

    @Override
    public Object visitThisExpression(Pparser.ThisExpressionContext ctx) {
        return new ThisExpression();
    }

    @Override
    public Object visitIdentifierExpression(Pparser.IdentifierExpressionContext ctx) {
        return new IdentifierExpression(ctx.IDENTIFIER().getText());
    }

    @Override
    public Object visitPostIncrementExpression(Pparser.PostIncrementExpressionContext ctx) {
        return new PostIncrementExpression(ctx.IDENTIFIER().getText());
    }

    @Override
    public Object visitPostDecrementExpression(Pparser.PostDecrementExpressionContext ctx) {
        return new PostDecrementExpression(ctx.IDENTIFIER().getText());
    }

    @Override
    public ASTNode visitLiteralExpression(Pparser.LiteralExpressionContext ctx) {

        return new ExistingExpression((ASTNode) visit(ctx.literal())).expression;
    }

    @Override
    public ASTNode visitCallingMethodExpression(Pparser.CallingMethodExpressionContext ctx) {

        return new ExistingExpression((ASTNode) visit(ctx.callingMethod())).expression;
    }

    @Override
    public Object visitDotExpression(Pparser.DotExpressionContext ctx) {
        ASTNode left = (ASTNode) visit(ctx.expression(0));
        ASTNode right = (ASTNode) visit(ctx.expression(1));
        return new DotExpression(left, right);
    }

    @Override
    public Object visitComparisonExpression(Pparser.ComparisonExpressionContext ctx) {
        ASTNode left = (ASTNode) visit(ctx.expression(0));
        String operator = ctx.compersion().getText();
        ASTNode right = (ASTNode) visit(ctx.expression(1));
        return new ComparisonExpression(left, operator, right);
    }

    @Override
    public Object visitOperatorExpression(Pparser.OperatorExpressionContext ctx) {
        ASTNode left = (ASTNode) visit(ctx.expression(0));
        String operator = ctx.operator().getText();
        ASTNode right = (ASTNode) visit(ctx.expression(1));
        return new OperatorExpression(left, operator, right);
    }

    @Override
    public Object visitGenericTypeExpression(Pparser.GenericTypeExpressionContext ctx) {
        ASTNode innerExpression = (ASTNode) visit(ctx.expression());
        String identifier = ctx.IDENTIFIER().getText();
        return new GenericTypeExpression(innerExpression, identifier);
    }

    @Override
    public Object visitTypeCastExpression(Pparser.TypeCastExpressionContext ctx) {
        ASTNode innerExpression = (ASTNode) visit(ctx.expression());
        String typeIdentifier = ctx.IDENTIFIER().getText();
        return new TypeCastExpression(innerExpression, typeIdentifier);
    }

    @Override
    public ASTNode visitDataStructureExpression(Pparser.DataStructureExpressionContext ctx) {
        return new ExistingExpression((ASTNode) visit(ctx.dataStructure())).expression;
    }
    @Override
    public ASTNode visitExpressionStatement(Pparser.ExpressionStatementContext ctx) {
        ASTNode expr = (ASTNode) visit(ctx.expression());
        return new Statement(expr);
    }
    @Override
    public Object visitComparisonExpressionid(Pparser.ComparisonExpressionidContext ctx) {
        String operator = ctx.compersion().getText();
        String identifier = ctx.IDENTIFIER().getText();
        return new ComparisonExpressionid(operator, identifier);
    }

    @Override
    public Object visitONEOR(Pparser.ONEORContext ctx) {
        Expression left = (Expression) visit(ctx.expression(0));
        Expression right = (Expression) visit(ctx.expression(1));
        return new ONEOR(left, right);
    }

    @Override
    public Object visitEXTRADOT(Pparser.EXTRADOTContext ctx) {
        Expression expr = (Expression) visit(ctx.expression());
        return new EXTRADOT(expr);
    }


// ---------- Jasmine -----------

   /* @Override
    public ASTNode visitJasmineStatement(AngularParser.JasmineStatementContext ctx) {
        if (ctx.jasmineDescribe() != null) {
            return visitJasmineDescribe(ctx.jasmineDescribe());
        } else if (ctx.jasmineIt() != null) {
            return visitJasmineIt(ctx.jasmineIt());
        } else if (ctx.jasmineBeforeEach() != null) {
            return visitJasmineBeforeEach(ctx.jasmineBeforeEach());
        } else if (ctx.jasmineAfterEach() != null) {
            return visitJasmineAfterEach(ctx.jasmineAfterEach());
        }
        return null;
    }*/

    @Override
    public ASTNode visitJasmineDescribe(Pparser.JasmineDescribeContext ctx) {
        String desc = ctx.String().getText().replace("\"", "");
        if (ctx.jasmineCallback() != null) {
            JasmineCallback callback = (JasmineCallback) visit(ctx.jasmineCallback());
            return new JasmineDescribe(desc, callback);
        } else if (ctx.arrowMethod() != null) {
            ArrowMethod arrowMethod = (ArrowMethod) visit(ctx.arrowMethod());
            JasmineCallback callback = new JasmineCallback(false, new ArrayList<>(), List.of(new JasmineIt(desc, null, null, arrowMethod)));
            return new JasmineDescribe(desc, callback);
        }
        return null;
    }

    @Override
    public ASTNode visitJasmineCallback(Pparser.JasmineCallbackContext ctx) {
        boolean isAsync = ctx.ASYNC() != null;

        List<String> params = new ArrayList<>();
        if (ctx.parameterList() != null) {
            ParameterList plist = (ParameterList) visit(ctx.parameterList());
            for (Parameter p : plist.getParameters()) {
                params.add(p.getName()); // ✅ هذا هو التعديل المهم
            }
        }

        List<JasmineStatement> statements = new ArrayList<>();
        for (var stmtCtx : ctx.jasmineStatement()) {
            JasmineStatement stmt = (JasmineStatement) visit(stmtCtx);
            if (stmt != null) statements.add(stmt);
        }

        return new JasmineCallback(isAsync, params, statements);
    }


    @Override
    public ASTNode visitJasmineIt(Pparser.JasmineItContext ctx)
    {
        String desc = ctx.String(0).getText().replace("\"", "");
        String optionalId = null;
        String optionalStr = null;

        if (ctx.IDENTIFIER() != null) optionalId = ctx.IDENTIFIER().getText();
        if (ctx.String().size() > 1) optionalStr = ctx.String(1).getText();

        ArrowMethod arrowMethod = (ArrowMethod) visit(ctx.arrowMethod());
        return new JasmineIt(desc, optionalId, optionalStr, arrowMethod);
    }


    @Override
    public ASTNode visitJasmineBeforeEach(Pparser.JasmineBeforeEachContext ctx) {
        System.out.println("✅ Visiting describe: " + ctx.getText());
        return new JasmineBeforeEach((ArrowMethod) visit(ctx.arrowMethod()));
    }

    @Override
    public ASTNode visitJasmineAfterEach(Pparser.JasmineAfterEachContext ctx) {
        return new JasmineAfterEach((ArrowMethod) visit(ctx.arrowMethod()));
    }

////////////////////html/////////////////

    @Override
    public ASTNode visitHtmlElement(Pparser.HtmlElementContext ctx) {
        if (ctx.HTML_TAG_NAME() == null) return null;

        String tagName = ctx.HTML_TAG_NAME().getText();
        List<HtmlAttribute> attributes = new ArrayList<>();

        if (ctx.htmlAttributes() != null) {
            for (Pparser.HtmlAttributeContext attrCtx : ctx.htmlAttributes().htmlAttribute()) {
                HtmlAttribute attr = visitHtmlAttribute(attrCtx);
                if (attr != null) attributes.add(attr);
            }
            for (Pparser.AngularAttributeContext angularAttrCtx : ctx.htmlAttributes().angularAttribute()) {
                HtmlAttribute attr = (HtmlAttribute) visitAngularAttribute(angularAttrCtx);
                if (attr != null) attributes.add(attr);
            }
        }


        List<ASTNode> children = new ArrayList<>();
        for (Pparser.HtmlContentContext content : ctx.htmlContent()) {
            ASTNode node = visitHtmlContent(content);
            if (node != null) children.add(node);
        }
        HtmlSemantic htmlSemantic = new HtmlSemantic();
        List<SemanticSymbol> semanticSymbols = htmlSemantic.analyze(
                tagName, attributes, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine()
        );

        boolean hasError = false;
        Set<String> printedErrors = new HashSet<>();

        for (SemanticSymbol sym : semanticSymbols) {
            if (sym.getErrorType() != null) {
                hasError = true;
                String err = sym.toString();
                if (!printedErrors.contains(err)) {
                    System.err.println("\u001B[31m❌ Semantic Error: " + err + "\u001B[0m");
                    printedErrors.add(err);
                }
            }
        }

        if (hasError) {
            System.exit(1);
        }
        RouterSemantic routerSemantic = new RouterSemantic(
                Arrays.asList("", "add", "edit/:id", "product/:id")
        );

        routerSemantic.analyze(tagName, attributes, ctx.start.getLine(), ctx.start.getCharPositionInLine());



        return new HtmlElement(tagName, attributes, children);
    }

    @Override
    public HtmlAttribute visitHtmlAttribute(Pparser.HtmlAttributeContext ctx) {
        String name = null;
        String value = null;

        if (ctx.HTML_ATTRIBUTE_NAME() != null) {
            name = ctx.HTML_ATTRIBUTE_NAME().getText();
        } else if (ctx.HTML_PROPERTY_BINDING() != null) {
            name = ctx.HTML_PROPERTY_BINDING().getText();
        } else if (ctx.HTML_EVENT_BINDING() != null) {
            name = ctx.HTML_EVENT_BINDING().getText();
        } else if (ctx.HTML_TWO_WAY_BINDING() != null) {
            name = ctx.HTML_TWO_WAY_BINDING().getText();
        } else if (ctx.HTML_STAR_BINDING() != null) {
            name = ctx.HTML_STAR_BINDING().getText();
        }

        if (ctx.HTML_ATTRIBUTE_VALUE() != null) {
            value = ctx.HTML_ATTRIBUTE_VALUE().getText().replaceAll("^['\"]|['\"]$", "");
        }

        return (name != null) ? new HtmlAttribute(name, value) : null;
    }
    @Override
    public HtmlAttribute visitAngularAttribute(Pparser.AngularAttributeContext ctx) {
        return new HtmlAttribute(ctx.getText(), null);
    }

    @Override
    public ASTNode visitHtmlContent(Pparser.HtmlContentContext ctx) {
        if (ctx.TEXT() != null) {
            return new TextNode(ctx.TEXT().getText());
        } else if (ctx.HTML_INTERPOLATION() != null) {
            String raw = ctx.HTML_INTERPOLATION().getText();
            String expr = raw.substring(2, raw.length() - 2).trim();
            return new Interpolation(expr);
        } else if (ctx.htmlElement() != null) {
            return visitHtmlElement(ctx.htmlElement());
        }
        return null;
    }

    // ---------- CSS ----------
    @Override
    public Stylesheet visitStylesheet(Pparser.StylesheetContext ctx) {
        if (ctx.styleBlock() == null) return new Stylesheet(new ArrayList<>());

        return (Stylesheet) visit(ctx.styleBlock());
    }

    @Override
    public Stylesheet visitStyleBlock(Pparser.StyleBlockContext ctx) {
        List<CssRule> rules = new ArrayList<>();
        if (ctx.cssRules() != null) {
            for (var ruleCtx : ctx.cssRules().cssRule()) {
                CssRule rule = (CssRule) visit(ruleCtx);
                if (rule != null) rules.add(rule);
            }
        }
        return new Stylesheet(rules);
    }



    @Override
    public CssRule visitCssRule(Pparser.CssRuleContext ctx) {
        // الآن selectors هو List<List<String>>
        List<List<String>> selectors = new ArrayList<>();

        for (var combined : ctx.cssSelector().combinedSelector()) {
            List<String> parts = new ArrayList<>();

            // كل simpleSelector داخل الـ combined selector (يحافظ على الترتيب)
            for (var simple : combined.simpleSelector()) {

                // class selectors: كل واحد عبارة عن TerminalNode (مثلاً ".product-detail")
                for (TerminalNode cls : simple.CSS_CLASS_SELECTOR()) {
                    parts.add("class:" + cls.getText()); // نحتفظ بنقطة بداية الاسم مثل ".product-detail"
                }

                // id selectors: كل واحد عبارة عن TerminalNode (مثلاً "#main")
                for (TerminalNode id : simple.CSS_ID_SELECTOR()) {
                    parts.add("id:" + id.getText());
                }

                // element selectors: كل واحد عبارة عن عنصر سياق elementSelector
                for (var el : simple.elementSelector()) {
                    parts.add("element:" + el.getText()); // مثلاً "img", "h2"
                }

                // pseudo-class: اختيارية
                if (simple.pseudoClass() != null) {
                    parts.add("pseudo:" + simple.pseudoClass().CSS_IDENTIFIER().getText()); // مثلاً "hover"
                }
            }

            // أضف قائمة الأجزاء كـ selector واحد (قائمة)
            selectors.add(parts);
        }

        // Declarations كما كانت
        List<CssDeclaration> declarations = new ArrayList<>();
        if (ctx.cssDeclarations() != null) {
            for (var declCtx : ctx.cssDeclarations().cssDeclaration()) {
                CssDeclaration decl = (CssDeclaration) visit(declCtx);
                if (decl != null) declarations.add(decl);
            }
        }

        return new CssRule(selectors, declarations);
    }

    @Override
    public CssDeclaration visitCssDeclaration(Pparser.CssDeclarationContext ctx) {
        String property = ctx.CSS_PROPERTY().getText();
        List<String> values = new ArrayList<>();
        for (var valCtx : ctx.cssValueList().cssValue()) {
            values.add(valCtx.getText());

        }
        return new CssDeclaration(property, values);
    }

}


