package main.accionesSemanticas;
import main.compilador.AnalizadorLexico;
import main.compilador.Token;

import java.util.concurrent.atomic.AtomicInteger;

public class AS15 extends AccionSemantica{
    public AS15(){}
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer) {

        // 1. Verificar que esté todo en minúsculas
      /*   if (!lexema.equals(lexema.toLowerCase())) {
            AnalizadorLexico.listaWarnings.add(
                    "Línea " + contadorLineas +
                            ": Palabra reservada '" + lexema + "' debe estar en minúsculas."
            );
        }

        // 2. Verificar si es palabra reservada
        if (AnalizadorLexico.listaPalabrasReservadas.containsKey(lexema)) {
            return lexema;
        } else {
            // 3. Si no es palabra reservada, procesar con ASLongitudStrings
            AccionSemantica as = new ASLongitudStrings();
            return as.run(lexema, contadorLineas);
        }
    } */
        return null;
    }
}
