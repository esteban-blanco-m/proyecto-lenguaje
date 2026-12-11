// Generated from Milenguaje.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MilenguajeParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MilenguajeVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProg(MilenguajeParser.ProgContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#sentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentencia(MilenguajeParser.SentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#bloque}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloque(MilenguajeParser.BloqueContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#declaracion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracion(MilenguajeParser.DeclaracionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#asignar}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignar(MilenguajeParser.AsignarContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#imprimir}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImprimir(MilenguajeParser.ImprimirContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#escanear}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEscanear(MilenguajeParser.EscanearContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#si}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSi(MilenguajeParser.SiContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#mientras}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMientras(MilenguajeParser.MientrasContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#para}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPara(MilenguajeParser.ParaContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#funcion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncion(MilenguajeParser.FuncionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#params}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParams(MilenguajeParser.ParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#retornar}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRetornar(MilenguajeParser.RetornarContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(MilenguajeParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#orExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrExpr(MilenguajeParser.OrExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#andExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExpr(MilenguajeParser.AndExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#eqExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqExpr(MilenguajeParser.EqExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#relExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelExpr(MilenguajeParser.RelExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#addExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddExpr(MilenguajeParser.AddExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#mulExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulExpr(MilenguajeParser.MulExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#powExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPowExpr(MilenguajeParser.PowExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#unExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnExpr(MilenguajeParser.UnExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#primario}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimario(MilenguajeParser.PrimarioContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#args}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgs(MilenguajeParser.ArgsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MilenguajeParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(MilenguajeParser.LiteralContext ctx);
}