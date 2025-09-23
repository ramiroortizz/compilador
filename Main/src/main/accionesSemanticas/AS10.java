package main.accionesSemanticas;
import main.compilador.AnalizadorLexico;
import main.compilador.TablaSimbolo;
import main.compilador.Token;

import java.util.concurrent.atomic.AtomicInteger;

public class AS10 extends AccionSemantica{
    public AS10(){}

    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer) {
        String resultado = "lexema";
        resultado = buffer.toString();
        if (resultado.length() <= 20){
            if (TablaSimbolo.tablaSimbolos.containsKey())
        }

        // 1. Verificar primer caracter
        /*if (resultado.length() == 0 || !Character.isUpperCase(resultado.charAt(0))) {
            AnalizadorLexico.listaWarnings.add(
                    "Línea " + contadorLineas +
                            ": Identificador '" + lexema + "' inválido. El primer caracter debe ser letra mayúscula."
            );
        }

        // 2. Verificar caracteres restantes
        for (int i = 1; i < resultado.length(); i++) {
            char c = resultado.charAt(i);
            if (!Character.isUpperCase(c) && !Character.isDigit(c) && c != '%') {
                AnalizadorLexico.listaWarnings.add(
                        "Línea " + contadorLineas +
                                ": Identificador '" + lexema + "' contiene caracter inválido '" + c + "'."
                );
            }
        }

        // 3. Verificar longitud y truncar si es necesario
        if (resultado.length() > 20) {
            String original = resultado;
            resultado = resultado.substring(0, 20);
            AnalizadorLexico.listaWarnings.add(
                    "Línea " + contadorLineas +
                            ": Identificador '" + original +
                            "' truncado a '" + resultado +
                            "' (máx 20 caracteres)."
            );
        }

        // 4. Agregar a la tabla de símbolos si no existe
        if (!AnalizadorLexico.tablaSimbolos.containsKey(resultado)) {
            AnalizadorLexico.tablaSimbolos.put(resultado, "IDENTIFICADOR_MAYUS");
        }

        return resultado;
    }*/
return null;}
}

