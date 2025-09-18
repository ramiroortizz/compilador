package main.accionesSemanticas;

import main.compilador.Token;

import java.util.Arrays;
import java.util.List;

public class AS1 extends AccionSemantica {
    private Character[] caracteres_permitidos = {'+','*','/','(',')','{','}','_',';',','};
    public Token run(String entrada, int contadorLineas){

        // Convertimos array a lista
        List<Character> lista = Arrays.asList(caracteres_permitidos);

        // Tomamos el primer caracter de entrada
        char c = entrada.charAt(0);

        if (lista.contains(c)) {
            return new Token(1,0,String.valueOf(c));
        } else {
            return null;
        }
    }
}
