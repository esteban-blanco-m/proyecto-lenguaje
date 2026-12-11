import org.antlr.v4.runtime.*;

public class SyntaxErrorListener extends BaseErrorListener {
  @Override
  public void syntaxError(Recognizer<?, ?> r, Object offendingSymbol,
                          int line, int charPos, String msg, RecognitionException e) {
    if (offendingSymbol instanceof Token t && t.getType() == Token.EOF) return; // no molestar con EOF
    String texto = (offendingSymbol instanceof Token) ? ((Token) offendingSymbol).getText() : "";
    System.err.printf("Error sintáctico en %d:%d cerca de '%s': %s%n", line, charPos, texto, msg);
    }
}