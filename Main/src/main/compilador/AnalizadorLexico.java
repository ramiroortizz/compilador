package main.compilador;

import java.io.IOException;
import java.nio.CharBuffer;
import java.util.Map;
import java.util.List;
import main.utilidades.CargadorMatrices;
import main.utilidades.Error;
import main.utilidades.LectorCodigoFuente;
import main.utilidades.Par;
import main.compilador.Token;
import main.accionesSemanticas.*;

public class AnalizadorLexico {
    private Map<Par, Integer> matriz_transicion_estados;
    private Map<Par, AccionSemantica> matriz_accion_semantica;
    private final String ruta_CSV_matriz_estados = "./CSVs/transicion.csv";
    private final String ruta_CSV_matriz_accion_semantica = "./CSVs/accionesSemanticas.csv";
    private final String ruta_codigo_fuente = "./CodigoFuente/CodigoFuente.txt";
    private int contador_lineas;
    private StringBuffer bufferCadena;
    private CharBuffer entrada;
    private Token yylval;
    private List<String> listaWarnings;
    private String[] palabrasReservadas;
    private LectorCodigoFuente lectorCodigoFuente;

    public AnalizadorLexico() {
        CargadorMatrices cargadorMatrices = new CargadorMatrices();
        matriz_transicion_estados = cargadorMatrices.cargarMatrizEstados(ruta_CSV_matriz_estados);
        this.contador_lineas = 1;
        matriz_accion_semantica = cargadorMatrices.cargarMatrizAcciones(ruta_CSV_matriz_accion_semantica);
        this.bufferCadena = new StringBuffer();
        this.palabrasReservadas = new String[]{
                "if",
                "int",
                "from",
                "to",
                "lambda",
                "trunc",
                "var",
                "endif",
                "print",
                "return",
                "for",
                "else",
                "cr"};
        this.lectorCodigoFuente = new LectorCodigoFuente(ruta_codigo_fuente);

    }



    public int getContador_lineas() {
        return contador_lineas;
    }
    //Aca en metodo de yylex, se le pasaba como parametro un buffer de caracteres "entrada", pero segun lo que entendi, el sintactico tiene que llamar a esta funcion y no le tiene que pasar una entrada, sino que lo tiene que llamar hasta que este le devuelva 0 (llego al final del archivo fuente)
    public int yylex() {
        int estado = 0;
        char c;
        while (lectorCodigoFuente.hasNext()) {
            if(bufferCadena.isEmpty()){
                c = lectorCodigoFuente.nextChar();
            }
            else{
                c = bufferCadena.charAt(0);
            }
            Par clave = new Par(String.valueOf(estado), String.valueOf(c));

            Integer nuevoEstado = matriz_transicion_estados.get(clave);
            AccionSemantica as = matriz_accion_semantica.get(clave);

            if (nuevoEstado != null) {
                estado = nuevoEstado;
                if (as != null) {
                    Token t = as.run(c, contador_lineas, bufferCadena);
                    if (t.getValor() < 0 ){
                        Error.getError((int)t.getValor());
                    }
                    estado = 0;
                    return t.getToken();

                }
            }else{
                estado = 0;
                System.out.println("Error léxico en línea " + contador_lineas +
                    ": carácter inesperado '" + c + "'");

            }

        }
        return 0;
    }
}