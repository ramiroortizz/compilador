package main.compilador;

import main.utilidades.Operando;
import main.utilidades.OperandoTerceto;
import main.utilidades.Terceto;

import java.util.ArrayList;
import java.util.List;

public class ManejadorTerceto {
    private final List<Terceto> tercetos = new ArrayList<Terceto>();
    private static ManejadorTerceto instancia;
    public static ManejadorTerceto getInstance() {
        if (instancia == null) {
            instancia = new ManejadorTerceto();
        }
        return instancia;
    }
    private ManejadorTerceto(){}
    public int nuevo (String operador, Operando op1, Operando op2){
        int numero = tercetos.size() + 1;
        tercetos.add(new Terceto(numero, operador, op1, op2));
        return numero;
    }
    public List<Terceto> getTercetos(){
        ArrayList<Terceto> aux = new ArrayList<>();
        aux.addAll(tercetos);
        return aux;
    }
    public void imprimir() {
        System.out.println("Tercetos:");
        for (Terceto t : tercetos) {
            System.out.println(t.toString());
        }
    }
    public Terceto getTerceto(int index){
        return tercetos.get(index - 1);
    }

    public int getProx(){
        return tercetos.size() + 1;
    };

    public void completarSalto(boolean operador,int nroTerceto, int destino){
        Terceto t = getTerceto(nroTerceto);
        if (operador) {
            t.setOperando2(new OperandoTerceto(destino));
        }
        else{
            t.setOperando1(new OperandoTerceto(destino));
        }
        }
}

