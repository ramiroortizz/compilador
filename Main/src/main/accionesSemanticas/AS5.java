package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;

import main.compilador.Parser;
import main.compilador.ParserVal;
import main.compilador.TablaSimbolo;
import main.compilador.Token;
import main.utilidades.EntradaTablaSimbolos;

public class AS5 extends AccionSemantica{
    public AS5() {
    }
    private Float verificarFloat(String entrada) {

        String convertido = entrada.replace("F", "E"); //cambia los f por e
        try {
            float valor = Float.parseFloat(convertido);
            //chequear rango
            if (valor == 0.0f) {
                return valor;
            }
            if (Math.abs(valor) >= 1.17549435E-38f && Math.abs(valor) <= 3.40282347E38f) {
                return valor;

            }
        } catch (NumberFormatException e) {
            return null; //no anduvo la conversion
        }
        catch (NullPointerException e){
            System.out.println("Error de puntero nulo");
            return null;
        }
        return null;
    }
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        String numeroStr = buffer.toString();    
        Float valor = verificarFloat(numeroStr); 
        buffer.setLength(0);
        buffer.append(entrada);
        TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
        if (valor != null) {
            if (!tablaSimbolo.contiene(numeroStr)){
                EntradaTablaSimbolos nuevaEntrada = new EntradaTablaSimbolos("float", valor, "constante", contadorLineas.get(),null);
                tablaSimbolo.agregarSimbolo(numeroStr,nuevaEntrada);
            }
            Parser.yylval = new ParserVal(tablaSimbolo.get(numeroStr));
            return new Token(258,valor,numeroStr, contadorLineas.get());
        } else {
            return new Token(300,-18,numeroStr, contadorLineas.get());
        }
    }
}
