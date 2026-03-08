// Generated from Lenguaje.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link LenguajeParser}.
 */
public interface LenguajeListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link LenguajeParser#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(LenguajeParser.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link LenguajeParser#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(LenguajeParser.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by {@link LenguajeParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracion(LenguajeParser.DeclaracionContext ctx);
	/**
	 * Exit a parse tree produced by {@link LenguajeParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracion(LenguajeParser.DeclaracionContext ctx);
	/**
	 * Enter a parse tree produced by {@link LenguajeParser#asignacion}.
	 * @param ctx the parse tree
	 */
	void enterAsignacion(LenguajeParser.AsignacionContext ctx);
	/**
	 * Exit a parse tree produced by {@link LenguajeParser#asignacion}.
	 * @param ctx the parse tree
	 */
	void exitAsignacion(LenguajeParser.AsignacionContext ctx);
	/**
	 * Enter a parse tree produced by {@link LenguajeParser#tipo}.
	 * @param ctx the parse tree
	 */
	void enterTipo(LenguajeParser.TipoContext ctx);
	/**
	 * Exit a parse tree produced by {@link LenguajeParser#tipo}.
	 * @param ctx the parse tree
	 */
	void exitTipo(LenguajeParser.TipoContext ctx);
	/**
	 * Enter a parse tree produced by {@link LenguajeParser#valor}.
	 * @param ctx the parse tree
	 */
	void enterValor(LenguajeParser.ValorContext ctx);
	/**
	 * Exit a parse tree produced by {@link LenguajeParser#valor}.
	 * @param ctx the parse tree
	 */
	void exitValor(LenguajeParser.ValorContext ctx);
}