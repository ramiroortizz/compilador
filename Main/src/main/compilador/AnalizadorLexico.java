package main.compilador;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import main.accionesSemanticas.*;
import main.utilidades.CargadorMatrices;
import main.utilidades.Error;
import main.utilidades.LectorCodigoFuente;
import main.utilidades.Par;

public class AnalizadorLexico {
    private static Map<Par, Integer> matriz_transicion_estados;
    private static  Map<Par, AccionSemantica> matriz_accion_semantica;
    private static final String ruta_CSV_matriz_estados = "./Main/CSVs/transicion.csv";
    private static final String ruta_CSV_matriz_accion_semantica = "./Main/CSVs/accionesSemanticas.csv";
    private static final String ruta_codigo_fuente = "./Main/CodigoFuente/CodigoFuente.txt";
    private static AtomicInteger contador_lineas;
    private static  StringBuffer bufferCadena;
    private static Map<String, Integer> palabrasReservadas = new HashMap<String,Integer>();
    private static LectorCodigoFuente lectorCodigoFuente;

    private static void instanciarPalabrasReservadas(){
        palabrasReservadas.put("float",286);
        palabrasReservadas.put("int",285);
        palabrasReservadas.put("from",261);
        palabrasReservadas.put("lambda",263);
        palabrasReservadas.put("trunc",264);
        palabrasReservadas.put("var",287);
        palabrasReservadas.put("print",283);
        palabrasReservadas.put("return",284);
        palabrasReservadas.put("for",260);
        palabrasReservadas.put("to",262);
        palabrasReservadas.put("if",280);
        palabrasReservadas.put("else",281);
        palabrasReservadas.put("endif",282);
        palabrasReservadas.put("cr",265);
    }
    public AnalizadorLexico() {
        CargadorMatrices cargadorMatrices = new CargadorMatrices();
        matriz_transicion_estados = cargadorMatrices.cargarMatrizEstados(ruta_CSV_matriz_estados);
        this.contador_lineas = new AtomicInteger();
        this.contador_lineas.getAndSet(1);
        matriz_accion_semantica = cargadorMatrices.cargarMatrizAcciones(ruta_CSV_matriz_accion_semantica);
        this.bufferCadena = new StringBuffer();
        instanciarPalabrasReservadas();
        this.lectorCodigoFuente = new LectorCodigoFuente(ruta_codigo_fuente);
    }

    public AtomicInteger getContador_lineas() {
        return contador_lineas;
    }
    //Aca en metodo de yylex, se le pasaba como parametro un buffer de caracteres "entrada", pero segun lo que entendi, el sintactico tiene que llamar a esta funcion y no le tiene que pasar una entrada, sino que lo tiene que llamar hasta que este le devuelva 0 (llego al final del archivo fuente)
    public static int yylex() {
        int estado = 0;
        char c;
        while (lectorCodigoFuente.hasNext()) {

            // En caso de que la accion semantica haya dejado algo para el estado 0
            if(!bufferCadena.isEmpty() && estado == 0){
                System.out.println("el buffer no esta limpio");
                c = bufferCadena.charAt(0);
                bufferCadena.setLength(0);
            }
            else{
                c = lectorCodigoFuente.nextChar();
            }

            //Se genera un par nuevo con el estado y el valor del caracter leido del codigo fuente
            Par clave = new Par(String.valueOf(estado), Character.valueOf(c));
            //Se busca ese estado y valor en la tabla de simbolos y en la de acciones semanticas
            Integer nuevoEstado = matriz_transicion_estados.get(clave);
            AccionSemantica as = matriz_accion_semantica.get(clave);



            //En caso de que el estado destino de la tabla de simbolos no sea el de error (78)
            if (nuevoEstado != 78) {
                System.out.println(clave + " --> " + nuevoEstado + " " + as.getClass().getName());
                //Se pasa al estado destino que figura en la tabla de transicion
                estado = nuevoEstado;

                //Se ejecuta la accion semantica que figura en la tabla de acciones semanticas
                Token t = as.run(c, contador_lineas, bufferCadena);

                //En el caso de que la accion semantica devuelva un token y el valor de este sea negativo (error) se muestra el error correspondiente
                if (t != null && t.getValor() < 0 ){
                    Error.getError((int)t.getValor());
                }

                //Si el estado es Final (77) se devuelve el entero que corresponde al token encontrado
                if (estado == 77){
                    /* if (c != ' ' && c != '\n' && c != '\t') {
                        // Devolver el carácter a la entrada para que lo analice el próximo token
                        
                    } */
                    System.out.println(t.getToken());
                    return t.getToken();
                }

            }else{
                //El estado es de error (78)
                System.out.println("Error léxico en línea " + contador_lineas +
                    ": carácter inesperado '" + c + "'");
            }
        }

        if (estado == 2 || estado == 4 || estado == 5 || estado == 7 || estado == 9 || estado == 14 || estado == 16 ) {
            Error.getError(-estado);
            return 0;
        }else{
            return 0;           // PREGUNTAR COMO HACER SI MUERE UN NUMERO EN 1.5 Y NO VIENE CUALQUIER COSA
        }
    }

    public static int getTokenPalabra(String palabra){
        if (palabrasReservadas.containsKey(palabra)){
            return palabrasReservadas.get(palabra);
        }
        return 0;
    }
    public static AtomicInteger getcontador_lineas(){
        return contador_lineas;
    }
}