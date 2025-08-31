package Antlr;

import AST.*;
import CodeGeneration.Generator;
import SymanticCheck.SymanticCheck;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import java.io.IOException;
import static org.antlr.v4.runtime.CharStreams.fromFileName;

public class Main {
    public static void main(String[] args) throws IOException {
//        String source = "allerrors.txt"; // or any of your test files
     //   String source = "testme.txt"; // or any of your test files
       // String source = "duplicateclass.txt"; // or any of your test files
      // String source = "htmlvariablematch.txt"; // or any of your test files
       String source = "nginterfaceimport.txt"; // or any of your test files
    //    String source = "ngvariablematch.txt"; // or any of your test files
    //    String source = "initerror.txt"; // or any of your test files
        CharStream charStream = fromFileName(source);

        // Lexing and parsing
        AngLexer lexer = new AngLexer(charStream);
        CommonTokenStream token = new CommonTokenStream(lexer);
        AngParser parser = new AngParser(token);
        ParseTree tree = parser.app();

        // AST generation
        BaseVisitor visitor = new BaseVisitor();
        App app = (App) visitor.visit(tree);
        Generator generator = new Generator();
       // System.out.println(tree.toStringTree(parser));
        //System.out.println(app.getImportRS().size());
       generator.generate(app);
        System.out.println("AST generated successfully:");
       // System.out.println(app);

//
    }
}