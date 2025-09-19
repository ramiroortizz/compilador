package main.compilador;

import java.nio.CharBuffer;
import java.util.Map;
import java.util.List;
import main.utilidades.CargadorMatrices;
import main.utilidades.Par;
import main.compilador.Token;
import main.accionesSemanticas.*;

public class AnalizadorLexico {
    private Map<Par, Integer> matriz_transicion_estados;
    private Map<Par, AccionSemantica> matriz_accion_semantica;
    private final String ruta_CSV_matriz_estados = "./CSVs/transicion.csv";
    private final String ruta_CSV_matriz_accion_semantica = "./CSVs/accionesSemanticas.csv";
    private int contador_lineas;
    private StringBuffer bufferCadena;
    private CharBuffer entrada;
    public Token yylval;
    public List<String> listaWarnings;

    public AnalizadorLexico() {
        CargadorMatrices cargadorMatrices = new CargadorMatrices();
        matriz_transicion_estados = cargadorMatrices.cargarMatrizEstados(ruta_CSV_matriz_estados);
        this.contador_lineas = 1;
        matriz_accion_semantica = cargadorMatrices.cargarMatrizAcciones(ruta_CSV_matriz_accion_semantica);
        this.bufferCadena = new StringBuffer();
    }

    public int getContador_lineas() {
        return contador_lineas;
    }

    public Token yylex(CharBuffer entrada) {
        int estado = 0;
        bufferCadena.setLength(0); // limpiar buffer
        
        while (entrada.hasRemaining()) {
            char c = entrada.get();
            Par clave = new Par(String.valueOf(estado), String.valueOf(c));

            Integer nuevoEstado = matriz_transicion_estados.get(clave);
            AccionSemantica as = matriz_accion_semantica.get(clave);

            if (nuevoEstado == null) {
                throw new RuntimeException("Error léxico en línea " + contador_lineas + 
                    ": carácter inesperado '" + c + "'");
            }

            if (as != null) {
                Token t = as.run(bufferCadena.toString(), contador_lineas);
                if (t != null) return t;
            } 

            bufferCadena.append(c);
            estado = nuevoEstado;

            if (c == '\n') contador_lineas++;
        }
        return new Token(Token.EOF, 0, "EOF");
    }
}