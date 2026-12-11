// Main.java
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;

public class Main {
  public static void main(String[] args) throws Exception {
    CharStream input = (args.length>0)
        ? CharStreams.fromPath(Paths.get(args[0]), StandardCharsets.UTF_8)
        : CharStreams.fromStream(System.in, StandardCharsets.UTF_8);

    MilenguajeLexer lexer = new MilenguajeLexer(input);
    CommonTokenStream tokens = new CommonTokenStream(lexer);
    MilenguajeParser parser = new MilenguajeParser(tokens);

    parser.removeErrorListeners();
    parser.addErrorListener(new SyntaxErrorListener());

    new EvalVisitor().visit(parser.prog());
    }
}