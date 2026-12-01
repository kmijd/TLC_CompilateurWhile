package compiler;

import org.antlr.runtime.ANTLRStringStream;
import org.antlr.runtime.CharStream;
import org.antlr.runtime.CommonTokenStream;
import org.antlr.runtime.RecognitionException;
import org.antlr.runtime.TokenStream;
import org.antlr.runtime.tree.CommonTree;

public class Main {

    public static void printAst(CommonTree tree, String indent) {
        if (tree == null) {
            return;
        }
        System.out.println(indent + tree.getText());
        for (int i = 0; i < tree.getChildCount(); i++) {
            printAst((CommonTree) tree.getChild(i), indent + "  ");
        }
    }

    public static void main(String[] args) {
        String code =
                "function add:\n"
                + "read A, B\n"
                + "%\n"
                + "Res := A;\n"
                + "nop\n"
                + "%\n"
                + "write Res\n"
                + "function main:\n"
                + "read X\n"
                + "%\n"
                + "Y := (add X nil)\n"
                + "%\n"
                + "write Y\n";

        try {
            CharStream input = new ANTLRStringStream(code);
            projetLexer lexer = new projetLexer(input);
            TokenStream tokens = new CommonTokenStream(lexer);
            projetParser parser = new projetParser(tokens);

            projetParser.start_return result = parser.start();

            int syntaxErrors = lexer.getNumberOfSyntaxErrors() + parser.getNumberOfSyntaxErrors();
            if (syntaxErrors > 0) {
                System.err.println("Erreurs de syntaxe : " + syntaxErrors);
                return;
            }

            CommonTree ast = (CommonTree) result.getTree();
            System.out.println("=== AST (forme linéaire) ===");
            System.out.println(ast != null ? ast.toStringTree() : "null");

            System.out.println("\n=== AST (arborescence) ===");
            printAst(ast, "");

            SymbolTableBuilder builder = new SymbolTableBuilder();
            SymbolTable table = builder.build(ast);

            System.out.println("\n=== Table des symboles ===");
            for (FunctionInfo func : table.getFunctions().values()) {
                System.out.println("Fonction '" + func.getName() + "'");
                System.out.println("  Entrées  : " + func.getInputs());
                System.out.println("  Sorties  : " + func.getOutputs());
                System.out.println("  Variables: " + func.getVariables().values());
            }

            if (table.hasErrors()) {
                System.err.println("\n=== Erreurs sémantiques ===");
                for (String err : table.getErrors()) {
                    System.err.println("  - " + err);
                }
            } else {
                System.out.println("\nAucune erreur sémantique détectée.");
            }
        } catch (RecognitionException e) {
            System.err.println("Erreur de parsing : " + e.getMessage());
        }
    }
}