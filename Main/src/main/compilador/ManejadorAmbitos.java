package main.compilador;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ManejadorAmbitos {
    private List<String> lista_ambitos;
    private static ManejadorAmbitos instancia;
    private int cant_lambdas;

    private ManejadorAmbitos(){
        cant_lambdas = 0;
        this.lista_ambitos = new ArrayList<String>();
    }
    public void nuevoAmbito(String nuevo){
        lista_ambitos.add(nuevo);
    }
    public String ambitoMasCercano(String ambito){
        //A este buscador de ambitos le pasamos la parte izquierda del prefijado, nos va a devolver el ambito mas cercano que tenga lo que le pasamos
        List<String> copia_lista = new ArrayList<>();
        copia_lista.addAll(lista_ambitos);
        while (!copia_lista.isEmpty()){
            String amb= copia_lista.getLast();
            String[] ambitosSeparados = amb.split(":");
            if (Objects.equals(ambitosSeparados[ambitosSeparados.length - 1],ambito)){
                return amb;
            }

            copia_lista.removeLast();
        }
        return null;
    }
    public String ambitoMasCercano(String lexema, String ambitoVar) {
        List<String> copia_lista = new ArrayList<>();
        copia_lista.addAll(lista_ambitos);

        while (!copia_lista.isEmpty()){
            String amb= copia_lista.getLast();
            if (Objects.equals(ambitoVar, amb)){
                if (TablaSimbolo.getInstance().contiene(lexema + ":" +amb)) {
                    return lexema + ":" + amb;
                }
            }
            copia_lista.removeLast();
        }
        return null;
    }
    public String getAmbitoActual(){
        if (lista_ambitos.isEmpty()){
            return "GLOBAL";
        }
        return lista_ambitos.getLast();
    }
    public void cerrarAmbito(){
        lista_ambitos.removeLast();
    }
    public static ManejadorAmbitos getInstance(){
        if (instancia == null){
            instancia = new ManejadorAmbitos();

        }
        return instancia;
    }
    public int getCant_lambdas(){
        return this.cant_lambdas;
    }
    public void aumentarLambdas(){
        this.cant_lambdas++;
    }
    public void disminuirLambdas(){
        this.cant_lambdas--;
    }
}
