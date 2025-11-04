package main.compilador;

import java.util.ArrayList;
import java.util.List;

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
