package main.utilidades;

public class Par {
    private String estado;
    private String valor_entrada;

    public Par(){}
    public void setEstado(String estado){
        this.estado = estado;
    }

    public void setValor_entrada(String valor_entrada){
        this.valor_entrada = valor_entrada;
    }

    public String getEstado(){
        return estado;
    }

    public String getValor_entrada(){
        return valor_entrada;
    }


}
