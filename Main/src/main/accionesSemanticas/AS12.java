package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;

import main.compilador.Parser;
import main.compilador.ParserVal;
import main.compilador.Token;

public class AS12 extends AccionSemantica {
    public AS12() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        String lexema = buffer.toString();
        Parser.yylval = new ParserVal(lexema);
        Token t =  new Token (buffer.charAt(0),0,lexema, contadorLineas.get());
        buffer.setLength(0);
        buffer.append(entrada);
        return t;
    }
}