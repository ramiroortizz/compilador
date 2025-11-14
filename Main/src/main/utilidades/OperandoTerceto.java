package main.utilidades;

public class OperandoTerceto implements Operando{
    int id_terceto;
    public OperandoTerceto (int id_operando){
        this.id_terceto = id_operando;
    }
    @Override
    public String toString(){
        return "["+id_terceto+"]";
    }
    public int getId(){
        return id_terceto;
    }
    public String getTipo() { return null; }
}
