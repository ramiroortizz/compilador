package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;

import main.compilador.*;
import main.utilidades.EntradaTablaSimbolos;

public class AS4 extends AccionSemantica{
    public AS4() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        //Cuando se detecta un entero, se toma como una contante y se agrega tambien a la tabla de simbolos
        String numeroStr = buffer.toString();
        buffer.setLength(0);
        TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();

        try {
            int valor = Integer.parseInt(numeroStr); // convierte a int
            if (valor >= -32768 && valor <= 32767) {
                if (!tablaSimbolo.contiene(numeroStr)) {
                    EntradaTablaSimbolos nuevaEntrada = new EntradaTablaSimbolos("Entero", Integer.parseInt(numeroStr), "constante", contadorLineas.get());
                    tablaSimbolo.agregarSimbolo(numeroStr,nuevaEntrada);
                }
                tablaSimbolo.mostrar();
                Parser.yylval = new ParserVal(tablaSimbolo.get(numeroStr));
                return new Token(257, valor, numeroStr, contadorLineas.get());
            }
            return new Token(257, -17, numeroStr, contadorLineas.get()); //Tuvo un error de fuera de rango
        }
        catch (NumberFormatException e) {
            return new Token(257, -17, numeroStr, contadorLineas.get()); //Tuvo un error de fuera de rango
        }
    }
}
