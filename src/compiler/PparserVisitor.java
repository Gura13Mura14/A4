// Generated from C:/Users/LENOVO/Downloads/Telegram Desktop/TheLast/src/compiler1/Pparser.g4 by ANTLR 4.13.1
package compiler;
import compiler.Pparser;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Pparser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface PparserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Pparser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Pparser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#scriptBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScriptBlock(Pparser.ScriptBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#tsStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTsStatement(Pparser.TsStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStatement(Pparser.ImportStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#importSpecifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportSpecifier(Pparser.ImportSpecifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#componentDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentDeclaration(Pparser.ComponentDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#selector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelector(Pparser.SelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#standalone}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStandalone(Pparser.StandaloneContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#url}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUrl(Pparser.UrlContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#imports}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImports(Pparser.ImportsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDeclaration(Pparser.MethodDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclaration(Pparser.FunctionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#arrowMethod}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowMethod(Pparser.ArrowMethodContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(Pparser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(Pparser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(Pparser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModifier(Pparser.ModifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclaration(Pparser.ClassDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassMember(Pparser.ClassMemberContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#ngOn}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgOn(Pparser.NgOnContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#constructorDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDecleration(Pparser.ConstructorDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#inputDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInputDeclaration(Pparser.InputDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#outputDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOutputDeclaration(Pparser.OutputDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(Pparser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(Pparser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyDeclaration(Pparser.PropertyDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProperty(Pparser.PropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#objectDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectDecleration(Pparser.ObjectDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#objectName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectName(Pparser.ObjectNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#objectInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectInit(Pparser.ObjectInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#objectType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectType(Pparser.ObjectTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteral(Pparser.ObjectLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(Pparser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(Pparser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DataStructureExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDataStructureExpression(Pparser.DataStructureExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectLiteralExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteralExpression(Pparser.ObjectLiteralExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComparisonExpressionid}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparisonExpressionid(Pparser.ComparisonExpressionidContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TypeCastExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeCastExpression(Pparser.TypeCastExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisExpression(Pparser.ThisExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectNameExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectNameExpression(Pparser.ObjectNameExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ONEOR}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitONEOR(Pparser.ONEORContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AssignmentExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentExpression(Pparser.AssignmentExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OptionalChainingExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOptionalChainingExpression(Pparser.OptionalChainingExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OperatorExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperatorExpression(Pparser.OperatorExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GenericTypeExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGenericTypeExpression(Pparser.GenericTypeExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ReturnExp}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnExp(Pparser.ReturnExpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PostDecrementExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostDecrementExpression(Pparser.PostDecrementExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectDeclarationExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectDeclarationExpression(Pparser.ObjectDeclarationExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExpressionList}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionList(Pparser.ExpressionListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PostIncrementExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostIncrementExpression(Pparser.PostIncrementExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Return}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturn(Pparser.ReturnContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DotExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDotExpression(Pparser.DotExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LiteralExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteralExpression(Pparser.LiteralExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CallingMethodExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallingMethodExpression(Pparser.CallingMethodExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierExpression(Pparser.IdentifierExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowMethodExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowMethodExpression(Pparser.ArrowMethodExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComparisonExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparisonExpression(Pparser.ComparisonExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TypeAssertionExpression}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeAssertionExpression(Pparser.TypeAssertionExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EXTRADOT}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEXTRADOT(Pparser.EXTRADOTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Await}
	 * labeled alternative in {@link Pparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAwait(Pparser.AwaitContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(Pparser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#elseIfStatment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElseIfStatment(Pparser.ElseIfStatmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#elseStatment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElseStatment(Pparser.ElseStatmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#shortIf}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShortIf(Pparser.ShortIfContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#shortElseIf}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShortElseIf(Pparser.ShortElseIfContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#shortelse}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShortelse(Pparser.ShortelseContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#arrowIf}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowIf(Pparser.ArrowIfContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#forStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatement(Pparser.ForStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatement(Pparser.WhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatement(Pparser.ExpressionStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(Pparser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#callingMethod}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallingMethod(Pparser.CallingMethodContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#dataStructure}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDataStructure(Pparser.DataStructureContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#itemsStructures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitItemsStructures(Pparser.ItemsStructuresContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#map}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMap(Pparser.MapContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList(Pparser.ListContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperator(Pparser.OperatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompersion(Pparser.CompersionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#eos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEos(Pparser.EosContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Describe}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescribe(Pparser.DescribeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code It}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIt(Pparser.ItContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BeforeEach}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeforeEach(Pparser.BeforeEachContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AfterEach}
	 * labeled alternative in {@link Pparser#jasmineStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterEach(Pparser.AfterEachContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#jasmineDescribe}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJasmineDescribe(Pparser.JasmineDescribeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#jasmineCallback}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJasmineCallback(Pparser.JasmineCallbackContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#jasmineIt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJasmineIt(Pparser.JasmineItContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#jasmineBeforeEach}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJasmineBeforeEach(Pparser.JasmineBeforeEachContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#jasmineAfterEach}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJasmineAfterEach(Pparser.JasmineAfterEachContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElement(Pparser.HtmlElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#htmlAttributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlAttributes(Pparser.HtmlAttributesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#angularAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAngularAttribute(Pparser.AngularAttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#htmlClosingTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlClosingTag(Pparser.HtmlClosingTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlAttribute(Pparser.HtmlAttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlContent(Pparser.HtmlContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#stylesheet}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStylesheet(Pparser.StylesheetContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#styleBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyleBlock(Pparser.StyleBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#cssRules}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssRules(Pparser.CssRulesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#cssRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssRule(Pparser.CssRuleContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#cssSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssSelector(Pparser.CssSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#combinedSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCombinedSelector(Pparser.CombinedSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#simpleSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleSelector(Pparser.SimpleSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#elementSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementSelector(Pparser.ElementSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#pseudoClass}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPseudoClass(Pparser.PseudoClassContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#cssDeclarations}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssDeclarations(Pparser.CssDeclarationsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#cssDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssDeclaration(Pparser.CssDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#cssValueList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssValueList(Pparser.CssValueListContext ctx);
	/**
	 * Visit a parse tree produced by {@link Pparser#cssValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssValue(Pparser.CssValueContext ctx);
}