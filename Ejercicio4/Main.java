package Ejercicio4;

/*Ejercicio 4:

Crea una clase Estudiante que tenga un nombre, un conjunto de asignaturas aprobadas y un conjunto de asignaturas pendientes.
Añade un método "cursarAsignatura(String asignatura, boolean aprobada)". Este método:
- Si la asignatura ya está en asignaturas aprobadas, imprime "Ya ha cursado esa asignatura".
- En caso contrario, tiene que poner la asignatura en "aprobadas" o en "pendientes" dependiendo del parámetro que se le pasa por entrada. **Ten en cuenta que si ya la tenía en asignaturas pendientes, y ahora la aprueba, también tienes que eliminarla de asignaturas pendientes - ahora está aprobada**

Añade un método mostrarEstudiante que imprima su nombre, las asignaturas que ha aprobado y las que tiene pendientes.

Añade un método "getAprobadas()" que devuelva el conjunto de asignaturas aprobadas.
Añade un método "getSuspensas()" que devuelva el conjunto de asignaturas suspensa.
Añade un método "getTodas()" que devuelva el conjunto de todas las asignaturas.


Crea una clase con main que tenga un conjunto de String con nombres de 5 asignaturas. En el main:
- Crea 2 estudiantes, "John" y "Wick".
- Recorre el array de asignaturas: para cada asignatura, pónsela a John y a Wick como aprobada o suspensa (haz un random de boolean); no tienen por qué tener la misma asignatura con la misma calificación.
- Elige a uno de los dos estudiantes. Obtén una asignatura que haya suspendido. Apruébasela. Imprime de nuevo su listado de asignaturas aprobadas.
 */

import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        String asignatura1="Matematicas";
        String asignatura2="Programacion";
        String asignatura3="Fisica";
        String asignatura4="Quimica";
        String asignatura5="Biologia";
        ArrayList<String> asignaturas= new ArrayList<>();
        asignaturas.add(asignatura1);
        asignaturas.add(asignatura2);
        asignaturas.add(asignatura3);
        asignaturas.add(asignatura4);
        asignaturas.add(asignatura5);

        Estudiante estudiante1= new Estudiante("John",new ArrayList<>(),new ArrayList<>());
        Estudiante estudiante2= new Estudiante("Wick",new ArrayList<>(),new ArrayList<>());

        for(String asignatura:asignaturas){
            Random random= new Random();
            boolean aprobada1=random.nextBoolean();
            boolean aprobada2=random.nextBoolean();
            estudiante1.cursarAsignatura(asignatura,aprobada1);
            estudiante2.cursarAsignatura(asignatura,aprobada2);
        }
        estudiante1.mostrarEstudiante(estudiante1);
        estudiante2.mostrarEstudiante(estudiante2);

    }
}
