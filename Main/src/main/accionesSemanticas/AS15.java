package main.accionesSemanticas;
import java.util.concurrent.atomic.AtomicInteger;
import main.compilador.AnalizadorLexico;
import main.compilador.Token;

public class AS15 extends AccionSemantica{
    public AS15(){}
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer) {
        String palabraReservada  = buffer.toString();
        Token t = null;
        int token = AnalizadorLexico.getTokenPalabra(palabraReservada);
        if (token != 0){
            t = new Token (token,0,palabraReservada);
        }
        else{
            t = new Token (300,-19,palabraReservada);
        }
        buffer.setLength(0);
        buffer.append(entrada);
        return t;
    }
}
