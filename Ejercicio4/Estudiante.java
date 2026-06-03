package Ejercicio4;

import java.util.ArrayList;
import java.util.Scanner;

public class Estudiante {
    String nombre;
    ArrayList<String> asignaturasAprobadas;
    ArrayList<String> asignaturasSuspensas;

    public Estudiante(String nombre, ArrayList<String> asignaturasAprobadas, ArrayList<String> asignaturasSuspensas) {
        this.nombre = nombre;
        this.asignaturasAprobadas = asignaturasAprobadas;
        this.asignaturasSuspensas = asignaturasSuspensas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<String> getAsignaturasSuspensas() {
        return asignaturasSuspensas;
    }

    public void setAsignaturasSuspensas(ArrayList<String> asignaturasSuspensas) {
        this.asignaturasSuspensas = asignaturasSuspensas;
    }

    public ArrayList<String> getAsignaturasAprobadas() {
        return asignaturasAprobadas;
    }

    public void setAsignaturasAprobadas(ArrayList<String> asignaturasAprobadas) {
        this.asignaturasAprobadas = asignaturasAprobadas;
    }

    public ArrayList<String> getTodas() {
        ArrayList<String> todas = new ArrayList<>();
        todas.addAll(asignaturasAprobadas);
        todas.addAll(asignaturasSuspensas);
        return (todas);
    }

    public void cursarAsignatura(String asignatura, boolean aprobada) {
        if (asignaturasAprobadas.contains(asignatura)) {
            System.out.println("Ya ha aprobado esa asignatura");
            return;
        }
        if (aprobada) {
            if (asignaturasSuspensas.contains(asignatura)) {
                System.out.println("La asignatura estaba suspensa pero ahora esta aprobada");
                asignaturasSuspensas.remove(asignatura);
            }
            asignaturasAprobadas.add(asignatura);
        } else {
            if (!asignaturasSuspensas.contains(asignatura)) {
                asignaturasSuspensas.add(asignatura);
            }
        }
    }
    public void mostrarEstudiante(Estudiante estudiante) {
        System.out.println(estudiante.nombre);
        System.out.println(estudiante.asignaturasAprobadas);
        System.out.println(estudiante.asignaturasSuspensas);
    }
}
