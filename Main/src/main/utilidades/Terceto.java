package main.utilidades;

public class Terceto {
    private int numero;
    private String operador;
    private Operando operando1;
    private Operando operando2;
    public Terceto (int numero, String operador, Operando operando1, Operando operando2) {
        this.numero = numero;
        this.operador = operador;
        this.operando1 = operando1;
        this.operando2 = operando2;
    }

    @Override
    public String toString() {
        if (operando1 == null && operando2 == null){
            return "Terceto{" +
                    "numero=" + numero +
                    ", operador='" + operador + '\'' +
                    ", operando1='" + "NULO"+ '\'' +
                    ", operando2='" + "NULO" + '\'' +
                    '}';
        }
        if (operando1 == null){
            return "Terceto{" +
                    "numero=" + numero +
                    ", operador='" + operador + '\'' +
                    ", operando1='" + "NULO"+ '\'' +
                    ", operando2='" + operando2.toString() + '\'' +
                    '}';
        }
        if (operando2 == null){
            return "Terceto{" +
                    "numero=" + numero +
                    ", operador='" + operador + '\'' +
                    ", operando1='" + operando1.toString()+ '\'' +
                    ", operando2='" + "NULO" + '\'' +
                    '}';
        }
        return "Terceto{" +
                "numero=" + numero +
                ", operador='" + operador + '\'' +
                ", operando1='" + operando1.toString() + '\'' +
                ", operando2='" + operando2.toString() + '\'' +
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
