package main.compilador;

import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import main.accionesSemanticas.*;
import main.utilidades.CargadorMatrices;
import main.utilidades.Error;
import main.utilidades.LectorCodigoFuente;
import main.utilidades.Par;

public class AnalizadorLexico {
    private Map<Par, Integer> matriz_transicion_estados;
    private Map<Par, AccionSemantica> matriz_accion_semantica;
    private final String ruta_CSV_matriz_estados = "./Main/CSVs/transicion.csv";
    private final String ruta_CSV_matriz_accion_semantica = "./Main/CSVs/accionesSemanticas.csv";
    private final String ruta_codigo_fuente = "./Main/CodigoFuente/CodigoFuente.txt";
    private AtomicInteger contador_lineas;
    private StringBuffer bufferCadena;
    private CharBuffer entrada;
    private Token yylval;
    private List<String> listaWarnings;
    private static HashMap<String,int> palabrasReservadas;
    private LectorCodigoFuente lectorCodigoFuente;

    public AnalizadorLexico() {
        CargadorMatrices cargadorMatrices = new CargadorMatrices();
        matriz_transicion_estados = cargadorMatrices.cargarMatrizEstados(ruta_CSV_matriz_estados);
        this.contador_lineas = new AtomicInteger();
        this.contador_lineas.getAndSet(1);
        matriz_accion_semantica = cargadorMatrices.cargarMatrizAcciones(ruta_CSV_matriz_accion_semantica);
        this.bufferCadena = new StringBuffer();
        this.palabrasReservadas = new HashMapt<String,int>();
        this.palabrasReservadas.put("if",280);
        this.palabrasReservadas.put("int",285);
        this.palabrasReservadas.put("from",261);
        this.palabrasReservadas.put("to",262);
        this.palabrasReservadas.put("lambda",263);
        this.palabrasReservadas.put("trunc",264);
        this.palabrasReservadas.put("var",287);
        this.palabrasReservadas.put("endif",282);
        this.palabrasReservadas.put("print",283);
        this.palabrasReservadas.put("return",284);
        this.palabrasReservadas.put("for",260);
        this.palabrasReservadas.put("else",281);
        this.palabrasReservadas.put("cr",265);
        this.lectorCodigoFuente = new LectorCodigoFuente(ruta_codigo_fuente);
        //System.out.println(matriz_transicion_estados);

    }



    public AtomicInteger getContador_lineas() {
        return contador_lineas;
    }
    //Aca en metodo de yylex, se le pasaba como parametro un buffer de caracteres "entrada", pero segun lo que entendi, el sintactico tiene que llamar a esta funcion y no le tiene que pasar una entrada, sino que lo tiene que llamar hasta que este le devuelva 0 (llego al final del archivo fuente)
    public int yylex() {
        int estado = 0;
        char c;
        while (lectorCodigoFuente.hasNext()) {
            if(!bufferCadena.isEmpty() && estado == 0){
                c = bufferCadena.charAt(0);
                bufferCadena.deleteCharAt(0);
            }
            else{
                c = lectorCodigoFuente.nextChar();
            }

            Par clave = new Par(String.valueOf(estado), String.valueOf(c));
            System.out.println(clave);
            System.out.println("El par es: Estado:"+clave.getEstado()+" Entrada recibida:"+clave.getValor_entrada());
            System.out.println("El mapa me dice que vaya a: "+matriz_transicion_estados.get(clave));
            Integer nuevoEstado = matriz_transicion_estados.get(clave);
            AccionSemantica as = matriz_accion_semantica.get(clave); //No funca porque no encuentra el )
            System.out.println("El buffer tiene: "+bufferCadena);
            if (nuevoEstado != 78) {   // No hubo error
                estado = nuevoEstado;
                Token t = as.run(c, contador_lineas, bufferCadena);
                if (t != null && t.getValor() < 0 ){
                    Error.getError((int)t.getValor());
                }
                if (estado == 77){      // Es estado final
                    if (c != ' ' && c != '\n' && c != '\t') {
                        // Devolver el carácter a la entrada para que lo analice el próximo token
                        System.out.println("El buffer tiene: "+bufferCadena);
                    }
                    return t.getToken();
                }

            }else{
                System.out.println("Error léxico en línea " + contador_lineas +
                    ": carácter inesperado '" + c + "'");
            }
        }

        if (estado == 77){
            return 0;
        }
        else{
            if (estado == 2 || estado == 4 || estado == 5 || estado == 7 || estado == 9 || estado == 14 || estado == 16 ) {
                Error.getError(-estado);
                return 0;
            }else{
                return 1;           // PREGUNTAR COMO HACER SI MUERE UN NUMERO EN 1.5 Y NO VIENE CUALQUIER COSA
            }
        }

    }

    public static int getTokenPalabra(String palabra){
        if (palabrasReservadas.containsKey(palabra)){
            return palabrasReservadas.get(palabra);
        }
        return 0;
    }
}