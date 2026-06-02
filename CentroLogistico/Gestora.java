package CentroLogistico;

import java.util.ArrayList;
import java.util.HashSet;

public class Gestora {
    private static final double pesoMaximo=25.5;
    private static int cantidadPaquetesRechazados=0;
    private String nombre;

    public Gestora(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public static int getCantidadPaquetesRechazados() {
        return cantidadPaquetesRechazados;
    }
    public  HashSet<Paquete> validarPaquete1(ArrayList<Paquete> paquetes){
        HashSet<Paquete> paquetesAprobados = new HashSet<>();
        for (Paquete p : paquetes) {
            if (p.getPeso()>pesoMaximo){
                cantidadPaquetesRechazados++;
            }else {
                paquetesAprobados.add(p);
            }
        }
        return paquetesAprobados;
    }
    public Paquete validarPaquete2(Paquete paquete)throws PaqueteSobrepesoException{
        if (paquete.getPeso()>pesoMaximo){
            cantidadPaquetesRechazados++;
            throw new PaqueteSobrepesoException("El paquete es demasiado pesado");
        }else {
            return paquete;
        }
    }





}
