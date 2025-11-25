package main.compilador;

import main.utilidades.*;

import java.util.ArrayList;
import java.util.List;

public class ManejadorTerceto {
    private final List<Terceto> tercetos = new ArrayList<>();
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
        Terceto tercetoNuevo = new Terceto(numero,operador,op1,op2);
        if (tercetoNuevo.getTipo() != null){
            tercetos.add(tercetoNuevo);
        } else if (op1 == null && op2 == null && operador.contains("lambda")) {
            tercetoNuevo.setTipo("lambda");
            tercetos.add(tercetoNuevo);
        }else if (op2 == null || op2.getTipo().equals("String")){
            //Esto es, si haces una asignacion multiple, y hay mas identificadores que valores se agrega un terceto que tiene como operando un OperandoString que dice "0"
            tercetoNuevo.setTipo("int");
            tercetos.add(tercetoNuevo);
        } else if (operador.contains("lambda")) {

            tercetoNuevo.setTipo("int");
            tercetos.add(tercetoNuevo);
        }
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
        try{
            return tercetos.get(index - 1);
        }
        catch(IndexOutOfBoundsException e){
            return null;
        }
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

