// Generated from Milenguaje.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MilenguajeParser}.
 */
public interface MilenguajeListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(MilenguajeParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(MilenguajeParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void enterSentencia(MilenguajeParser.SentenciaContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void exitSentencia(MilenguajeParser.SentenciaContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#bloque}.
	 * @param ctx the parse tree
	 */
	void enterBloque(MilenguajeParser.BloqueContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#bloque}.
	 * @param ctx the parse tree
	 */
	void exitBloque(MilenguajeParser.BloqueContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracion(MilenguajeParser.DeclaracionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracion(MilenguajeParser.DeclaracionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#asignar}.
	 * @param ctx the parse tree
	 */
	void enterAsignar(MilenguajeParser.AsignarContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#asignar}.
	 * @param ctx the parse tree
	 */
	void exitAsignar(MilenguajeParser.AsignarContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#imprimir}.
	 * @param ctx the parse tree
	 */
	void enterImprimir(MilenguajeParser.ImprimirContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#imprimir}.
	 * @param ctx the parse tree
	 */
	void exitImprimir(MilenguajeParser.ImprimirContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#escanear}.
	 * @param ctx the parse tree
	 */
	void enterEscanear(MilenguajeParser.EscanearContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#escanear}.
	 * @param ctx the parse tree
	 */
	void exitEscanear(MilenguajeParser.EscanearContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#si}.
	 * @param ctx the parse tree
	 */
	void enterSi(MilenguajeParser.SiContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#si}.
	 * @param ctx the parse tree
	 */
	void exitSi(MilenguajeParser.SiContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#mientras}.
	 * @param ctx the parse tree
	 */
	void enterMientras(MilenguajeParser.MientrasContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#mientras}.
	 * @param ctx the parse tree
	 */
	void exitMientras(MilenguajeParser.MientrasContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#para}.
	 * @param ctx the parse tree
	 */
	void enterPara(MilenguajeParser.ParaContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#para}.
	 * @param ctx the parse tree
	 */
	void exitPara(MilenguajeParser.ParaContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#funcion}.
	 * @param ctx the parse tree
	 */
	void enterFuncion(MilenguajeParser.FuncionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#funcion}.
	 * @param ctx the parse tree
	 */
	void exitFuncion(MilenguajeParser.FuncionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#params}.
	 * @param ctx the parse tree
	 */
	void enterParams(MilenguajeParser.ParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#params}.
	 * @param ctx the parse tree
	 */
	void exitParams(MilenguajeParser.ParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#retornar}.
	 * @param ctx the parse tree
	 */
	void enterRetornar(MilenguajeParser.RetornarContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#retornar}.
	 * @param ctx the parse tree
	 */
	void exitRetornar(MilenguajeParser.RetornarContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(MilenguajeParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(MilenguajeParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#orExpr}.
	 * @param ctx the parse tree
	 */
	void enterOrExpr(MilenguajeParser.OrExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#orExpr}.
	 * @param ctx the parse tree
	 */
	void exitOrExpr(MilenguajeParser.OrExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void enterAndExpr(MilenguajeParser.AndExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void exitAndExpr(MilenguajeParser.AndExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#eqExpr}.
	 * @param ctx the parse tree
	 */
	void enterEqExpr(MilenguajeParser.EqExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#eqExpr}.
	 * @param ctx the parse tree
	 */
	void exitEqExpr(MilenguajeParser.EqExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#relExpr}.
	 * @param ctx the parse tree
	 */
	void enterRelExpr(MilenguajeParser.RelExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#relExpr}.
	 * @param ctx the parse tree
	 */
	void exitRelExpr(MilenguajeParser.RelExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#addExpr}.
	 * @param ctx the parse tree
	 */
	void enterAddExpr(MilenguajeParser.AddExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#addExpr}.
	 * @param ctx the parse tree
	 */
	void exitAddExpr(MilenguajeParser.AddExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#mulExpr}.
	 * @param ctx the parse tree
	 */
	void enterMulExpr(MilenguajeParser.MulExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#mulExpr}.
	 * @param ctx the parse tree
	 */
	void exitMulExpr(MilenguajeParser.MulExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#powExpr}.
	 * @param ctx the parse tree
	 */
	void enterPowExpr(MilenguajeParser.PowExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#powExpr}.
	 * @param ctx the parse tree
	 */
	void exitPowExpr(MilenguajeParser.PowExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#unExpr}.
	 * @param ctx the parse tree
	 */
	void enterUnExpr(MilenguajeParser.UnExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#unExpr}.
	 * @param ctx the parse tree
	 */
	void exitUnExpr(MilenguajeParser.UnExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#primario}.
	 * @param ctx the parse tree
	 */
	void enterPrimario(MilenguajeParser.PrimarioContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#primario}.
	 * @param ctx the parse tree
	 */
	void exitPrimario(MilenguajeParser.PrimarioContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#args}.
	 * @param ctx the parse tree
	 */
	void enterArgs(MilenguajeParser.ArgsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#args}.
	 * @param ctx the parse tree
	 */
	void exitArgs(MilenguajeParser.ArgsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MilenguajeParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(MilenguajeParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link MilenguajeParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(MilenguajeParser.LiteralContext ctx);
}