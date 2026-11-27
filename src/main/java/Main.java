import org.antlr.runtime.ANTLRStringStream;
import org.antlr.runtime.CharStream;
import org.antlr.runtime.CommonTokenStream;
import org.antlr.runtime.RecognitionException;
import org.antlr.runtime.TokenStream;
import org.antlr.runtime.tree.CommonTree;

public class Main {

    public static void main(String[] args) {
        String code =
                "function main:\n"
                + "read X\n"
                + "%\n"
                + "nop\n"
                + "%\n"
                + "write Y\n";

        try {
            CharStream input = new ANTLRStringStream(code);
            projetLexer lexer = new projetLexer(input);
            TokenStream tokens = new CommonTokenStream(lexer);
            projetParser parser = new projetParser(tokens);

            projetParser.start_return result = parser.start();

            int nbErreurs = lexer.getNumberOfSyntaxErrors() + parser.getNumberOfSyntaxErrors();
            if (nbErreurs > 0) {
                System.err.println("Erreurs de syntaxe : " + nbErreurs);
                return;
            }

            CommonTree ast = (CommonTree) result.getTree();
            System.out.println("AST : " + ast.toStringTree());
        } catch (RecognitionException e) {
            System.err.println("Erreur de parsing : " + e.getMessage());
        }
    }
}