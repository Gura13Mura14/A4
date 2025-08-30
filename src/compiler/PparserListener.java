// Generated from C:/Users/LENOVO/Downloads/Telegram Desktop/TheLast/src/compiler1/Pparser.g4 by ANTLR 4.13.1
package compiler;
import compiler.Pparser;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Pparser}.
 */
public interface PparserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Pparser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Pparser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Pparser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#scriptBlock}.
	 * @param ctx the parse tree
	 */
	void enterScriptBlock(Pparser.ScriptBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#scriptBlock}.
	 * @param ctx the parse tree
	 */
	void exitScriptBlock(Pparser.ScriptBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#tsStatement}.
	 * @param ctx the parse tree
	 */
	void enterTsStatement(Pparser.TsStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#tsStatement}.
	 * @param ctx the parse tree
	 */
	void exitTsStatement(Pparser.TsStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportStatement(Pparser.ImportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportStatement(Pparser.ImportStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#importSpecifier}.
	 * @param ctx the parse tree
	 */
	void enterImportSpecifier(Pparser.ImportSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#importSpecifier}.
	 * @param ctx the parse tree
	 */
	void exitImportSpecifier(Pparser.ImportSpecifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#componentDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterComponentDeclaration(Pparser.ComponentDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#componentDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitComponentDeclaration(Pparser.ComponentDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelector(Pparser.SelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelector(Pparser.SelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#standalone}.
	 * @param ctx the parse tree
	 */
	void enterStandalone(Pparser.StandaloneContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#standalone}.
	 * @param ctx the parse tree
	 */
	void exitStandalone(Pparser.StandaloneContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#url}.
	 * @param ctx the parse tree
	 */
	void enterUrl(Pparser.UrlContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#url}.
	 * @param ctx the parse tree
	 */
	void exitUrl(Pparser.UrlContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#imports}.
	 * @param ctx the parse tree
	 */
	void enterImports(Pparser.ImportsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#imports}.
	 * @param ctx the parse tree
	 */
	void exitImports(Pparser.ImportsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMethodDeclaration(Pparser.MethodDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMethodDeclaration(Pparser.MethodDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclaration(Pparser.FunctionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclaration(Pparser.FunctionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#arrowMethod}.
	 * @param ctx the parse tree
	 */
	void enterArrowMethod(Pparser.ArrowMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#arrowMethod}.
	 * @param ctx the parse tree
	 */
	void exitArrowMethod(Pparser.ArrowMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(Pparser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(Pparser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterList(Pparser.ParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterList(Pparser.ParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(Pparser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(Pparser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterModifier(Pparser.ModifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitModifier(Pparser.ModifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclaration(Pparser.ClassDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclaration(Pparser.ClassDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterClassMember(Pparser.ClassMemberContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitClassMember(Pparser.ClassMemberContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#ngOn}.
	 * @param ctx the parse tree
	 */
	void enterNgOn(Pparser.NgOnContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#ngOn}.
	 * @param ctx the parse tree
	 */
	void exitNgOn(Pparser.NgOnContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#constructorDecleration}.
	 * @param ctx the parse tree
	 */
	void enterConstructorDecleration(Pparser.ConstructorDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#constructorDecleration}.
	 * @param ctx the parse tree
	 */
	void exitConstructorDecleration(Pparser.ConstructorDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#inputDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInputDeclaration(Pparser.InputDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#inputDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInputDeclaration(Pparser.InputDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#outputDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterOutputDeclaration(Pparser.OutputDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#outputDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitOutputDeclaration(Pparser.OutputDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(Pparser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(Pparser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(Pparser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(Pparser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPropertyDeclaration(Pparser.PropertyDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPropertyDeclaration(Pparser.PropertyDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#property}.
	 * @param ctx the parse tree
	 */
	void enterProperty(Pparser.PropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#property}.
	 * @param ctx the parse tree
	 */
	void exitProperty(Pparser.PropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#objectDecleration}.
	 * @param ctx the parse tree
	 */
	void enterObjectDecleration(Pparser.ObjectDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#objectDecleration}.
	 * @param ctx the parse tree
	 */
	void exitObjectDecleration(Pparser.ObjectDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#objectName}.
	 * @param ctx the parse tree
	 */
	void enterObjectName(Pparser.ObjectNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#objectName}.
	 * @param ctx the parse tree
	 */
	void exitObjectName(Pparser.ObjectNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#objectInit}.
	 * @param ctx the parse tree
	 */
	void enterObjectInit(Pparser.ObjectInitContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#objectInit}.
	 * @param ctx the parse tree
	 */
	void exitObjectInit(Pparser.ObjectInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#objectType}.
	 * @param ctx the parse tree
	 */
	void enterObjectType(Pparser.ObjectTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#objectType}.
	 * @param ctx the parse tree
	 */
	void exitObjectType(Pparser.ObjectTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteral(Pparser.ObjectLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteral(Pparser.ObjectLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(Pparser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(Pparser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(Pparser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(Pparser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DataStructureExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterDataStructureExpression(Pparser.DataStructureExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DataStructureExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitDataStructureExpression(Pparser.DataStructureExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectLiteralExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteralExpression(Pparser.ObjectLiteralExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectLiteralExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteralExpression(Pparser.ObjectLiteralExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ComparisonExpressionid}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterComparisonExpressionid(Pparser.ComparisonExpressionidContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ComparisonExpressionid}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitComparisonExpressionid(Pparser.ComparisonExpressionidContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TypeCastExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterTypeCastExpression(Pparser.TypeCastExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TypeCastExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitTypeCastExpression(Pparser.TypeCastExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterThisExpression(Pparser.ThisExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitThisExpression(Pparser.ThisExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectNameExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterObjectNameExpression(Pparser.ObjectNameExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectNameExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitObjectNameExpression(Pparser.ObjectNameExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ONEOR}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterONEOR(Pparser.ONEORContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ONEOR}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitONEOR(Pparser.ONEORContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AssignmentExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentExpression(Pparser.AssignmentExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AssignmentExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentExpression(Pparser.AssignmentExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OptionalChainingExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOptionalChainingExpression(Pparser.OptionalChainingExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OptionalChainingExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOptionalChainingExpression(Pparser.OptionalChainingExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OperatorExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOperatorExpression(Pparser.OperatorExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OperatorExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOperatorExpression(Pparser.OperatorExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code GenericTypeExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterGenericTypeExpression(Pparser.GenericTypeExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code GenericTypeExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitGenericTypeExpression(Pparser.GenericTypeExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReturnExp}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterReturnExp(Pparser.ReturnExpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReturnExp}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitReturnExp(Pparser.ReturnExpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PostDecrementExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPostDecrementExpression(Pparser.PostDecrementExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PostDecrementExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPostDecrementExpression(Pparser.PostDecrementExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectDeclarationExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterObjectDeclarationExpression(Pparser.ObjectDeclarationExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectDeclarationExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitObjectDeclarationExpression(Pparser.ObjectDeclarationExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExpressionList}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionList(Pparser.ExpressionListContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExpressionList}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionList(Pparser.ExpressionListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PostIncrementExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPostIncrementExpression(Pparser.PostIncrementExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PostIncrementExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPostIncrementExpression(Pparser.PostIncrementExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Return}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterReturn(Pparser.ReturnContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Return}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitReturn(Pparser.ReturnContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DotExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterDotExpression(Pparser.DotExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DotExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitDotExpression(Pparser.DotExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterLiteralExpression(Pparser.LiteralExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitLiteralExpression(Pparser.LiteralExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CallingMethodExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterCallingMethodExpression(Pparser.CallingMethodExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CallingMethodExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitCallingMethodExpression(Pparser.CallingMethodExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdentifierExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierExpression(Pparser.IdentifierExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentifierExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierExpression(Pparser.IdentifierExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowMethodExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterArrowMethodExpression(Pparser.ArrowMethodExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowMethodExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitArrowMethodExpression(Pparser.ArrowMethodExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ComparisonExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterComparisonExpression(Pparser.ComparisonExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ComparisonExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitComparisonExpression(Pparser.ComparisonExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TypeAssertionExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterTypeAssertionExpression(Pparser.TypeAssertionExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TypeAssertionExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitTypeAssertionExpression(Pparser.TypeAssertionExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EXTRADOT}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterEXTRADOT(Pparser.EXTRADOTContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EXTRADOT}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitEXTRADOT(Pparser.EXTRADOTContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Await}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAwait(Pparser.AwaitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Await}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAwait(Pparser.AwaitContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(Pparser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(Pparser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#elseIfStatment}.
	 * @param ctx the parse tree
	 */
	void enterElseIfStatment(Pparser.ElseIfStatmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#elseIfStatment}.
	 * @param ctx the parse tree
	 */
	void exitElseIfStatment(Pparser.ElseIfStatmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#elseStatment}.
	 * @param ctx the parse tree
	 */
	void enterElseStatment(Pparser.ElseStatmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#elseStatment}.
	 * @param ctx the parse tree
	 */
	void exitElseStatment(Pparser.ElseStatmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#shortIf}.
	 * @param ctx the parse tree
	 */
	void enterShortIf(Pparser.ShortIfContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#shortIf}.
	 * @param ctx the parse tree
	 */
	void exitShortIf(Pparser.ShortIfContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#shortElseIf}.
	 * @param ctx the parse tree
	 */
	void enterShortElseIf(Pparser.ShortElseIfContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#shortElseIf}.
	 * @param ctx the parse tree
	 */
	void exitShortElseIf(Pparser.ShortElseIfContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#shortelse}.
	 * @param ctx the parse tree
	 */
	void enterShortelse(Pparser.ShortelseContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#shortelse}.
	 * @param ctx the parse tree
	 */
	void exitShortelse(Pparser.ShortelseContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#arrowIf}.
	 * @param ctx the parse tree
	 */
	void enterArrowIf(Pparser.ArrowIfContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#arrowIf}.
	 * @param ctx the parse tree
	 */
	void exitArrowIf(Pparser.ArrowIfContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#forStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStatement(Pparser.ForStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#forStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStatement(Pparser.ForStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatement(Pparser.WhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatement(Pparser.WhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatement(Pparser.ExpressionStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatement(Pparser.ExpressionStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(Pparser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(Pparser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#callingMethod}.
	 * @param ctx the parse tree
	 */
	void enterCallingMethod(Pparser.CallingMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#callingMethod}.
	 * @param ctx the parse tree
	 */
	void exitCallingMethod(Pparser.CallingMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#dataStructure}.
	 * @param ctx the parse tree
	 */
	void enterDataStructure(Pparser.DataStructureContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#dataStructure}.
	 * @param ctx the parse tree
	 */
	void exitDataStructure(Pparser.DataStructureContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void enterItemsStructures(Pparser.ItemsStructuresContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void exitItemsStructures(Pparser.ItemsStructuresContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#map}.
	 * @param ctx the parse tree
	 */
	void enterMap(Pparser.MapContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#map}.
	 * @param ctx the parse tree
	 */
	void exitMap(Pparser.MapContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#list}.
	 * @param ctx the parse tree
	 */
	void enterList(Pparser.ListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#list}.
	 * @param ctx the parse tree
	 */
	void exitList(Pparser.ListContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#operator}.
	 * @param ctx the parse tree
	 */
	void enterOperator(Pparser.OperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#operator}.
	 * @param ctx the parse tree
	 */
	void exitOperator(Pparser.OperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterCompersion(Pparser.CompersionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitCompersion(Pparser.CompersionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#eos}.
	 * @param ctx the parse tree
	 */
	void enterEos(Pparser.EosContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#eos}.
	 * @param ctx the parse tree
	 */
	void exitEos(Pparser.EosContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Describe}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 */
	void enterDescribe(Pparser.DescribeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Describe}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 */
	void exitDescribe(Pparser.DescribeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code It}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 */
	void enterIt(Pparser.ItContext ctx);
	/**
	 * Exit a parse tree produced by the {@code It}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 */
	void exitIt(Pparser.ItContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BeforeEach}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 */
	void enterBeforeEach(Pparser.BeforeEachContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BeforeEach}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 */
	void exitBeforeEach(Pparser.BeforeEachContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AfterEach}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 */
	void enterAfterEach(Pparser.AfterEachContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AfterEach}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 */
	void exitAfterEach(Pparser.AfterEachContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#jasmineDescribe}.
	 * @param ctx the parse tree
	 */
	void enterJasmineDescribe(Pparser.JasmineDescribeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#jasmineDescribe}.
	 * @param ctx the parse tree
	 */
	void exitJasmineDescribe(Pparser.JasmineDescribeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#jasmineCallback}.
	 * @param ctx the parse tree
	 */
	void enterJasmineCallback(Pparser.JasmineCallbackContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#jasmineCallback}.
	 * @param ctx the parse tree
	 */
	void exitJasmineCallback(Pparser.JasmineCallbackContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#jasmineIt}.
	 * @param ctx the parse tree
	 */
	void enterJasmineIt(Pparser.JasmineItContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#jasmineIt}.
	 * @param ctx the parse tree
	 */
	void exitJasmineIt(Pparser.JasmineItContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#jasmineBeforeEach}.
	 * @param ctx the parse tree
	 */
	void enterJasmineBeforeEach(Pparser.JasmineBeforeEachContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#jasmineBeforeEach}.
	 * @param ctx the parse tree
	 */
	void exitJasmineBeforeEach(Pparser.JasmineBeforeEachContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#jasmineAfterEach}.
	 * @param ctx the parse tree
	 */
	void enterJasmineAfterEach(Pparser.JasmineAfterEachContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#jasmineAfterEach}.
	 * @param ctx the parse tree
	 */
	void exitJasmineAfterEach(Pparser.JasmineAfterEachContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElement(Pparser.HtmlElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElement(Pparser.HtmlElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#htmlAttributes}.
	 * @param ctx the parse tree
	 */
	void enterHtmlAttributes(Pparser.HtmlAttributesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#htmlAttributes}.
	 * @param ctx the parse tree
	 */
	void exitHtmlAttributes(Pparser.HtmlAttributesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#angularAttribute}.
	 * @param ctx the parse tree
	 */
	void enterAngularAttribute(Pparser.AngularAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#angularAttribute}.
	 * @param ctx the parse tree
	 */
	void exitAngularAttribute(Pparser.AngularAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#htmlClosingTag}.
	 * @param ctx the parse tree
	 */
	void enterHtmlClosingTag(Pparser.HtmlClosingTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#htmlClosingTag}.
	 * @param ctx the parse tree
	 */
	void exitHtmlClosingTag(Pparser.HtmlClosingTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void enterHtmlAttribute(Pparser.HtmlAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void exitHtmlAttribute(Pparser.HtmlAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterHtmlContent(Pparser.HtmlContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitHtmlContent(Pparser.HtmlContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#stylesheet}.
	 * @param ctx the parse tree
	 */
	void enterStylesheet(Pparser.StylesheetContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#stylesheet}.
	 * @param ctx the parse tree
	 */
	void exitStylesheet(Pparser.StylesheetContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#styleBlock}.
	 * @param ctx the parse tree
	 */
	void enterStyleBlock(Pparser.StyleBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#styleBlock}.
	 * @param ctx the parse tree
	 */
	void exitStyleBlock(Pparser.StyleBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#cssRules}.
	 * @param ctx the parse tree
	 */
	void enterCssRules(Pparser.CssRulesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#cssRules}.
	 * @param ctx the parse tree
	 */
	void exitCssRules(Pparser.CssRulesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#cssRule}.
	 * @param ctx the parse tree
	 */
	void enterCssRule(Pparser.CssRuleContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#cssRule}.
	 * @param ctx the parse tree
	 */
	void exitCssRule(Pparser.CssRuleContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#cssSelector}.
	 * @param ctx the parse tree
	 */
	void enterCssSelector(Pparser.CssSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#cssSelector}.
	 * @param ctx the parse tree
	 */
	void exitCssSelector(Pparser.CssSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#combinedSelector}.
	 * @param ctx the parse tree
	 */
	void enterCombinedSelector(Pparser.CombinedSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#combinedSelector}.
	 * @param ctx the parse tree
	 */
	void exitCombinedSelector(Pparser.CombinedSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelector(Pparser.SimpleSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelector(Pparser.SimpleSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#elementSelector}.
	 * @param ctx the parse tree
	 */
	void enterElementSelector(Pparser.ElementSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#elementSelector}.
	 * @param ctx the parse tree
	 */
	void exitElementSelector(Pparser.ElementSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#pseudoClass}.
	 * @param ctx the parse tree
	 */
	void enterPseudoClass(Pparser.PseudoClassContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#pseudoClass}.
	 * @param ctx the parse tree
	 */
	void exitPseudoClass(Pparser.PseudoClassContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#cssDeclarations}.
	 * @param ctx the parse tree
	 */
	void enterCssDeclarations(Pparser.CssDeclarationsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#cssDeclarations}.
	 * @param ctx the parse tree
	 */
	void exitCssDeclarations(Pparser.CssDeclarationsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#cssDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterCssDeclaration(Pparser.CssDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#cssDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitCssDeclaration(Pparser.CssDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#cssValueList}.
	 * @param ctx the parse tree
	 */
	void enterCssValueList(Pparser.CssValueListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#cssValueList}.
	 * @param ctx the parse tree
	 */
	void exitCssValueList(Pparser.CssValueListContext ctx);
	/**
	 * Enter a parse tree produced by {@link Pparser#cssValue}.
	 * @param ctx the parse tree
	 */
	void enterCssValue(Pparser.CssValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link Pparser#cssValue}.
	 * @param ctx the parse tree
	 */
	void exitCssValue(Pparser.CssValueContext ctx);
}