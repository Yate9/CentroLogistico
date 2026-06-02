package CentroLogistico;

import java.util.Objects;

public class Paquete {
    private String codigo;
    private String destino;
    private double peso;

    public Paquete(String codigo, String destino, double peso) {
        this.codigo = codigo;
        this.destino = destino;
        this.peso = peso;
    }
    public String getCodigo() {
        return codigo;
    }
    public String getDestino() {
        return destino;
    }
    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Paquete paquete)) return false;
        return Objects.equals(codigo, paquete.codigo);
    }
    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return codigo + " " + destino + " " + peso;
    }
}
