package EjercicioParaExamen;

public class Numeros {
    int numero;
    int cantidad= 0;

    public Numeros(int numero) {
        this.numero = numero;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    public String toString() {
        return numero+" "+cantidad;
    }
}
