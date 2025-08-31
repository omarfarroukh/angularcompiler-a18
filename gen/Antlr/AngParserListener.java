// Generated from C:/Users/Yasser/Documents/NetBeansProjects/compiler_project/src/Antlr/AngParser.g4 by ANTLR 4.13.2
package Antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link AngParser}.
 */
public interface AngParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link AngParser#app}.
	 * @param ctx the parse tree
	 */
	void enterApp(AngParser.AppContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#app}.
	 * @param ctx the parse tree
	 */
	void exitApp(AngParser.AppContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#importR}.
	 * @param ctx the parse tree
	 */
	void enterImportR(AngParser.ImportRContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#importR}.
	 * @param ctx the parse tree
	 */
	void exitImportR(AngParser.ImportRContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#exports}.
	 * @param ctx the parse tree
	 */
	void enterExports(AngParser.ExportsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#exports}.
	 * @param ctx the parse tree
	 */
	void exitExports(AngParser.ExportsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(AngParser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(AngParser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#decorater}.
	 * @param ctx the parse tree
	 */
	void enterDecorater(AngParser.DecoraterContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#decorater}.
	 * @param ctx the parse tree
	 */
	void exitDecorater(AngParser.DecoraterContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#componentConfig}.
	 * @param ctx the parse tree
	 */
	void enterComponentConfig(AngParser.ComponentConfigContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#componentConfig}.
	 * @param ctx the parse tree
	 */
	void exitComponentConfig(AngParser.ComponentConfigContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelector(AngParser.SelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelector(AngParser.SelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#imports}.
	 * @param ctx the parse tree
	 */
	void enterImports(AngParser.ImportsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#imports}.
	 * @param ctx the parse tree
	 */
	void exitImports(AngParser.ImportsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#templateUrl}.
	 * @param ctx the parse tree
	 */
	void enterTemplateUrl(AngParser.TemplateUrlContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#templateUrl}.
	 * @param ctx the parse tree
	 */
	void exitTemplateUrl(AngParser.TemplateUrlContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#template}.
	 * @param ctx the parse tree
	 */
	void enterTemplate(AngParser.TemplateContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#template}.
	 * @param ctx the parse tree
	 */
	void exitTemplate(AngParser.TemplateContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#styleUrls}.
	 * @param ctx the parse tree
	 */
	void enterStyleUrls(AngParser.StyleUrlsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#styleUrls}.
	 * @param ctx the parse tree
	 */
	void exitStyleUrls(AngParser.StyleUrlsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#map}.
	 * @param ctx the parse tree
	 */
	void enterMap(AngParser.MapContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#map}.
	 * @param ctx the parse tree
	 */
	void exitMap(AngParser.MapContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(AngParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(AngParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#array}.
	 * @param ctx the parse tree
	 */
	void enterArray(AngParser.ArrayContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#array}.
	 * @param ctx the parse tree
	 */
	void exitArray(AngParser.ArrayContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#subValue}.
	 * @param ctx the parse tree
	 */
	void enterSubValue(AngParser.SubValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#subValue}.
	 * @param ctx the parse tree
	 */
	void exitSubValue(AngParser.SubValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#objectInArray}.
	 * @param ctx the parse tree
	 */
	void enterObjectInArray(AngParser.ObjectInArrayContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#objectInArray}.
	 * @param ctx the parse tree
	 */
	void exitObjectInArray(AngParser.ObjectInArrayContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#property}.
	 * @param ctx the parse tree
	 */
	void enterProperty(AngParser.PropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#property}.
	 * @param ctx the parse tree
	 */
	void exitProperty(AngParser.PropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#valueOfProperty}.
	 * @param ctx the parse tree
	 */
	void enterValueOfProperty(AngParser.ValueOfPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#valueOfProperty}.
	 * @param ctx the parse tree
	 */
	void exitValueOfProperty(AngParser.ValueOfPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#variable}.
	 * @param ctx the parse tree
	 */
	void enterVariable(AngParser.VariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#variable}.
	 * @param ctx the parse tree
	 */
	void exitVariable(AngParser.VariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#variableValue}.
	 * @param ctx the parse tree
	 */
	void enterVariableValue(AngParser.VariableValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#variableValue}.
	 * @param ctx the parse tree
	 */
	void exitVariableValue(AngParser.VariableValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#constructor}.
	 * @param ctx the parse tree
	 */
	void enterConstructor(AngParser.ConstructorContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#constructor}.
	 * @param ctx the parse tree
	 */
	void exitConstructor(AngParser.ConstructorContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#vv}.
	 * @param ctx the parse tree
	 */
	void enterVv(AngParser.VvContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#vv}.
	 * @param ctx the parse tree
	 */
	void exitVv(AngParser.VvContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#function}.
	 * @param ctx the parse tree
	 */
	void enterFunction(AngParser.FunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#function}.
	 * @param ctx the parse tree
	 */
	void exitFunction(AngParser.FunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#functionParams}.
	 * @param ctx the parse tree
	 */
	void enterFunctionParams(AngParser.FunctionParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#functionParams}.
	 * @param ctx the parse tree
	 */
	void exitFunctionParams(AngParser.FunctionParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void enterFunctionBody(AngParser.FunctionBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void exitFunctionBody(AngParser.FunctionBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#thisCall}.
	 * @param ctx the parse tree
	 */
	void enterThisCall(AngParser.ThisCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#thisCall}.
	 * @param ctx the parse tree
	 */
	void exitThisCall(AngParser.ThisCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#dotdot}.
	 * @param ctx the parse tree
	 */
	void enterDotdot(AngParser.DotdotContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#dotdot}.
	 * @param ctx the parse tree
	 */
	void exitDotdot(AngParser.DotdotContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#print}.
	 * @param ctx the parse tree
	 */
	void enterPrint(AngParser.PrintContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#print}.
	 * @param ctx the parse tree
	 */
	void exitPrint(AngParser.PrintContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(AngParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(AngParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#html}.
	 * @param ctx the parse tree
	 */
	void enterHtml(AngParser.HtmlContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#html}.
	 * @param ctx the parse tree
	 */
	void exitHtml(AngParser.HtmlContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#html_open}.
	 * @param ctx the parse tree
	 */
	void enterHtml_open(AngParser.Html_openContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#html_open}.
	 * @param ctx the parse tree
	 */
	void exitHtml_open(AngParser.Html_openContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#html_close}.
	 * @param ctx the parse tree
	 */
	void enterHtml_close(AngParser.Html_closeContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#html_close}.
	 * @param ctx the parse tree
	 */
	void exitHtml_close(AngParser.Html_closeContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#html_single_line}.
	 * @param ctx the parse tree
	 */
	void enterHtml_single_line(AngParser.Html_single_lineContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#html_single_line}.
	 * @param ctx the parse tree
	 */
	void exitHtml_single_line(AngParser.Html_single_lineContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#ngIf}.
	 * @param ctx the parse tree
	 */
	void enterNgIf(AngParser.NgIfContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#ngIf}.
	 * @param ctx the parse tree
	 */
	void exitNgIf(AngParser.NgIfContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#ngFor}.
	 * @param ctx the parse tree
	 */
	void enterNgFor(AngParser.NgForContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#ngFor}.
	 * @param ctx the parse tree
	 */
	void exitNgFor(AngParser.NgForContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#src}.
	 * @param ctx the parse tree
	 */
	void enterSrc(AngParser.SrcContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#src}.
	 * @param ctx the parse tree
	 */
	void exitSrc(AngParser.SrcContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#htmlClass}.
	 * @param ctx the parse tree
	 */
	void enterHtmlClass(AngParser.HtmlClassContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#htmlClass}.
	 * @param ctx the parse tree
	 */
	void exitHtmlClass(AngParser.HtmlClassContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#click}.
	 * @param ctx the parse tree
	 */
	void enterClick(AngParser.ClickContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#click}.
	 * @param ctx the parse tree
	 */
	void exitClick(AngParser.ClickContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#html_body}.
	 * @param ctx the parse tree
	 */
	void enterHtml_body(AngParser.Html_bodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#html_body}.
	 * @param ctx the parse tree
	 */
	void exitHtml_body(AngParser.Html_bodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#functioncall}.
	 * @param ctx the parse tree
	 */
	void enterFunctioncall(AngParser.FunctioncallContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#functioncall}.
	 * @param ctx the parse tree
	 */
	void exitFunctioncall(AngParser.FunctioncallContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#arrowfunction}.
	 * @param ctx the parse tree
	 */
	void enterArrowfunction(AngParser.ArrowfunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#arrowfunction}.
	 * @param ctx the parse tree
	 */
	void exitArrowfunction(AngParser.ArrowfunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#litechain}.
	 * @param ctx the parse tree
	 */
	void enterLitechain(AngParser.LitechainContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#litechain}.
	 * @param ctx the parse tree
	 */
	void exitLitechain(AngParser.LitechainContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#alt}.
	 * @param ctx the parse tree
	 */
	void enterAlt(AngParser.AltContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#alt}.
	 * @param ctx the parse tree
	 */
	void exitAlt(AngParser.AltContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#router_link}.
	 * @param ctx the parse tree
	 */
	void enterRouter_link(AngParser.Router_linkContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#router_link}.
	 * @param ctx the parse tree
	 */
	void exitRouter_link(AngParser.Router_linkContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#name}.
	 * @param ctx the parse tree
	 */
	void enterName(AngParser.NameContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#name}.
	 * @param ctx the parse tree
	 */
	void exitName(AngParser.NameContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#value2}.
	 * @param ctx the parse tree
	 */
	void enterValue2(AngParser.Value2Context ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#value2}.
	 * @param ctx the parse tree
	 */
	void exitValue2(AngParser.Value2Context ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#attributeValue}.
	 * @param ctx the parse tree
	 */
	void enterAttributeValue(AngParser.AttributeValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#attributeValue}.
	 * @param ctx the parse tree
	 */
	void exitAttributeValue(AngParser.AttributeValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#cssCode}.
	 * @param ctx the parse tree
	 */
	void enterCssCode(AngParser.CssCodeContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#cssCode}.
	 * @param ctx the parse tree
	 */
	void exitCssCode(AngParser.CssCodeContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#cssKey}.
	 * @param ctx the parse tree
	 */
	void enterCssKey(AngParser.CssKeyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#cssKey}.
	 * @param ctx the parse tree
	 */
	void exitCssKey(AngParser.CssKeyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#cssInner}.
	 * @param ctx the parse tree
	 */
	void enterCssInner(AngParser.CssInnerContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#cssInner}.
	 * @param ctx the parse tree
	 */
	void exitCssInner(AngParser.CssInnerContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#interfaceCode}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceCode(AngParser.InterfaceCodeContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#interfaceCode}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceCode(AngParser.InterfaceCodeContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngParser#test}.
	 * @param ctx the parse tree
	 */
	void enterTest(AngParser.TestContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngParser#test}.
	 * @param ctx the parse tree
	 */
	void exitTest(AngParser.TestContext ctx);
}