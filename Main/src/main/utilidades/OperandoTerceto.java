package main.utilidades;

import main.compilador.ManejadorTerceto;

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
    public String getTipo() {
        ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
        Terceto apuntado = manejadorTerceto.getTerceto(id_terceto);
        return apuntado.getTipo();
    }
    @Override
    public void setTipo(String tipo){
        ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
        Terceto apuntado = manejadorTerceto.getTerceto(id_terceto);
        apuntado.setTipo(tipo);
    }
}
