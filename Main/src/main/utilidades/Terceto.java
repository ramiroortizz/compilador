package main.utilidades;

public class Terceto {
    private int numero;
    private String operador;
    private String operador1;
    private String operador2;
    public Terceto (int numero, String operador, String operador1, String operador2) {
        this.numero = numero;
        this.operador = operador;
        this.operador1 = operador1;
        this.operador2 = operador2;
    }

    @Override
    public String toString() {
        return "Terceto{" +
                "numero=" + numero +
                ", operador='" + operador + '\'' +
                ", operador1='" + operador1 + '\'' +
                ", operador2='" + operador2 + '\'' +
                '}';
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
    public String getOperador1() {
        return operador1;
    }
    public void setOperador1(String operador1) {
        this.operador1 = operador1;
    }
    public String getOperador2() {
        return operador2;
    }
    public void setOperador2(String operador2) {
        this.operador2 = operador2;
    }
}
