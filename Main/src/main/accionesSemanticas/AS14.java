package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;

import main.compilador.Parser;
import main.compilador.ParserVal;
import main.compilador.Token;

public class AS14 extends AccionSemantica {
    public AS14() {
    }

    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer) {
        // buffer contiene los dos caracteres del posible operador
        String op = buffer.toString();
        Token t = null;

        switch (op) {
            case "<=":
                Parser.yylval = new ParserVal("<=");
                t = new Token(274, 0, "<=", contadorLineas.get());
                break;
            case ">=":
                Parser.yylval = new ParserVal(">=");
                t = new Token(273, 0, ">=", contadorLineas.get());
                break;
            case "==":
                Parser.yylval = new ParserVal("==");
                t = new Token(271, 0, "==", contadorLineas.get());
                break;
            case "=!":
                Parser.yylval = new ParserVal("=!");
                t = new Token(272, 0, "=!", contadorLineas.get());
                break;
            case ":=":
                Parser.yylval = new ParserVal(":=");
                t = new Token(270, 0, ":=", contadorLineas.get());
                break;
            case "->":
                Parser.yylval = new ParserVal("->");
                t = new Token(275, 0, "->", contadorLineas.get());
                break;
            default:
                break;
        }

        buffer.setLength(0);
        buffer.append(entrada);

        return t;
    }
}
