package Ejercicio2;

import java.util.ArrayList;
import java.util.Scanner;

/*Ejercicio 2:
Crea una lista de números enteros. Recuerda que las listas son de Objetos, no de tipos Básicos; Java implementa el objeto Integer para los enteros, Double para los double, Float para los float, Boolean para los boolean...
- añade varios números
- muestra todos los números
- muestra cuantos números hay en total
- calcula la suma total
- calcula el número mayor*/

public class Main {
    void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Iniciando el programa");
        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(5);
        int contador = 0;
        for (Integer numero : numeros) {
            System.out.println(numero);
            contador++;
        }
        System.out.println("Hay un total de "+contador+" numeros");

        int suma = 0;
        for (Integer numero : numeros) {
            suma += numero;
        }
        System.out.println("La suma total es: "+suma);

        int mayor = 0;
        for (Integer numero : numeros){
            if (numero>mayor){
                mayor = numero;
            }
        }
        System.out.println("El numero mayor es: "+mayor);
    }
}
