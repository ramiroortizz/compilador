package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;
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
                t = new Token(274, contadorLineas.get(), "<=");
                break;
            case ">=":
                t = new Token(273, contadorLineas.get(), ">=");
                break;
            case "==":
                t = new Token(271, contadorLineas.get(), "==");
                break;
            case "=!":
                t = new Token(272, contadorLineas.get(), "=!");
                break;
            case ":=":
                t = new Token(270, contadorLineas.get(), ":=");
                break;
            case "->":
                t = new Token(275, contadorLineas.get(), "->");
                break;
            default:
                break;
        }

        // 🔹 limpiar el buffer y devolver el caracter extra
        buffer.setLength(0);
        buffer.append(entrada);

        return t;
    }
}
