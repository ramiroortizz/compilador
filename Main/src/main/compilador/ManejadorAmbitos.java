package main.compilador;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ManejadorAmbitos {
    private List<String> lista_ambitos;
    private static ManejadorAmbitos instancia;

    private ManejadorAmbitos(){
        this.lista_ambitos = new ArrayList<String>();
    }
    public void nuevoAmbito(String nuevo){
        lista_ambitos.add(nuevo);
        System.out.println("Se creo un ambito nuevo");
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
}
