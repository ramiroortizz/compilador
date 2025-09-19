package main.utilidades;
import java.util.Objects;

public class Par {
    private String estado;
    private String valor_entrada;

    public Par() {}

    public Par(String estado, String valor_entrada) {
        this.estado = estado;
        this.valor_entrada = valor_entrada;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Par)) return false;
        Par par = (Par) o;
        return Objects.equals(estado, par.estado) &&
               Objects.equals(valor_entrada, par.valor_entrada);
    }

    @Override
    public int hashCode() {
        return Objects.hash(estado, valor_entrada);
    }

    @Override
    public String toString() {
        return "(" + estado + ", " + valor_entrada + ")";
    }
}
