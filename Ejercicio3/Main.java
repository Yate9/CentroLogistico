package Ejercicio3;


/*Ejercicio 3:
Crea un programa que almacene una variable inventario que contenga para cada tipo de item el número que poseemos.

- Añade 2 "anillo"
- Añade 1 "pulsera"
- Añade 3 "piercing"
- Añade 1 "anillo" más.
- Muestra la cantidad de cada uno que hay almacenada.
- Elimina la pulsera (que no aparezca).
- Comprueba que la pulsera ya no existe.

Debe permitir:
- añadir objetos
- incrementar cantidad si ya existe
- mostrar todos los objetos con su cantidad

En el mismo main, añade 2 objetos, muéstralos, */

import java.util.ArrayList;

public class Main {
    void main() {

        System.out.println("Empezando el programa");

        Objetos anillo = new Objetos("anillo", 2);
        Objetos pulsera = new Objetos("pulsera", 1);
        Objetos piercing = new Objetos("piercing", 3);

        ArrayList<Objetos> inventario = new ArrayList<>();
        inventario.add(anillo);
        inventario.add(pulsera);
        inventario.add(piercing);

        anillo.cantidad++;

        MostrarInventario(inventario);
        inventario.remove(pulsera);
        MostrarInventario(inventario);

    }
    public static void MostrarInventario(ArrayList<Objetos> inventario) {
        for (Objetos objeto : inventario) {
            System.out.println("Del objeto: "+objeto.getNombre()+" hay un total de "+objeto.getCantidad());
        }
    }
}
