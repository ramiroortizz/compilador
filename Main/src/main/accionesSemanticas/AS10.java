package main.accionesSemanticas;
import java.util.concurrent.atomic.AtomicInteger;

import main.compilador.*;
import main.utilidades.EntradaTablaSimbolos;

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
        if (!tablaSimbolo.contiene(resultado)){
            // Si no esta en la tabla de simbolos se crea una nueva entrada y se le pasa al sintactico por yylval la entrada de la tabla de simbolos que corresponde
            // pasa a yylval la entrada a la tabla de simbolos con ese valor
            EntradaTablaSimbolos nuevaEntrada = new EntradaTablaSimbolos(null,resultado,null,contadorLineas.get(),null);
            tablaSimbolo.agregarSimbolo(resultado,nuevaEntrada);
            Parser.yylval = new ParserVal(nuevaEntrada);

            return new Token(Token.IDENTIFICADOR, 0,resultado, contadorLineas.get());
        }else{
            // Si esta en la tabla de simbolos hay que pasar el valor de la entrada que correspone con ese lexema ademas del token de identificador
            Token token = new Token(Token.IDENTIFICADOR,0,resultado, contadorLineas.get());
            Parser.yylval = new ParserVal(tablaSimbolo.get(resultado));
            return token;
        }
    }
}