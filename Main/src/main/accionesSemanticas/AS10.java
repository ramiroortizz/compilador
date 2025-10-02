package main.accionesSemanticas;
import java.util.concurrent.atomic.AtomicInteger;
import main.compilador.TablaSimbolo;
import main.compilador.Token;

public class AS10 extends AccionSemantica{
    public AS10(){}
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer) {
        String resultado = buffer.toString();
        TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
        buffer.setLength(0);
        buffer.append(entrada);
        if (resultado.length() > 20){
            String resultado2 = resultado;
            resultado = resultado.substring(0,20);
            System.out.println("Warning: El identificador "+resultado2+" es demasiado largo. Se trunca a 20 caracteres."+resultado);
        }
        // Preguntar si esta en tabla de simbolos
        if (tablaSimbolo.contiene(resultado)){
            return tablaSimbolo.get(resultado);
        }else{
            // Si no esta, agregarlo
            Token token = new Token(Token.IDENTIFICADOR,0,resultado, contadorLineas.get());
            tablaSimbolo.agregarSimbolo(resultado,token);
            return token;
        }
    }
}