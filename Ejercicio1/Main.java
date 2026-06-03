package Ejercicio1;

import java.util.HashSet;
import java.util.Scanner;

/*Ejercicio 1:
Crea un programa que:
- Lea por teclado 3 palabras (un bucle...).
- Las guarde en una estructura de datos SIN duplicados
- Imprima todas las palabras en dicha estructura */

public class Main {
    void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Empezando el programa");
        HashSet<String> palabras = new HashSet<>();
        for (int i = 0; i < 3; i++) {
            System.out.println("Dime la palabra número: "+(i+1));
            String palabra = sc.nextLine();
            palabras.add(palabra);
        }
        System.out.println(palabras);
    }
}
