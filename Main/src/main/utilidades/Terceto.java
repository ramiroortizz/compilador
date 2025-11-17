package main.utilidades;

import main.compilador.TablaCompatibilidad;

public class Terceto {
    private int numero;
    private String operador;
    private Operando operando1;
    private Operando operando2;
    private String tipo;
    public Terceto (int numero, String operador, Operando operando1, Operando operando2) {
        this.numero = numero;
        this.operador = operador;
        this.operando1 = operando1;
        this.operando2 = operando2;
        if (this.operando1 != null && this.operando2 != null) {
            System.out.println(operador);
            this.tipo = TablaCompatibilidad.getInstance().obtenerTipoResultado(this.operando1.getTipo(), this.operando2.getTipo(), this.operador);
            System.out.println("Operando 1 tipo: "+ operando1.getTipo() );
            System.out.println("Operando 2 tipo: "+ operando2.getTipo() );
            System.out.println(this.tipo);
        }

    }

    public String getTipo(){
        return this.tipo;
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    @Override
    public String toString() {
        if (operando1 == null && operando2 == null){
            return numero + " ( " + operador + " , - " + ", - " + " ) "+ "Tipo: " + this.tipo;
        }
        if (operando1 == null){
            return numero + " ( " + operador + " , - , " + operando2.toString() + " ) "+ "Tipo: " + this.tipo;
        }
        if (operando2 == null){
            return numero + " ( " + operador + " , " + operando1.toString() + " , - " + ") "+ "Tipo: " + this.tipo;
        }
        return numero + " ( " + operador + " , " + operando1.toString() + " , " + operando2.toString() + " ) "+ "Tipo: " + this.tipo;
    }
    public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    public String getOperador() {
        return operador;
    }
    public void setOperador(String operador) {
        this.operador = operador;
    }
    public Operando getOperando1() {
        return operando1;
    }
    public void setOperando1(Operando operando1) {
        this.operando1 = operando1;
    }
    public Operando getOperando2() {
        return operando2;
    }
    public void setOperando2(Operando operando2) {
        this.operando2 = operando2;
    }
}
