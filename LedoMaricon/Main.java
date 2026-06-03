package LedoMaricon;


/*
1-100 números aleatorios(0 a 100): se pueden repetir
2-Mostrar un menú (infinito -> si quiero ver los pares escojo la opción 1), veo
el resultado por consola y debe salir el menú de nuevo SIN calcular de nuevo
los números aleatorios.
A la hora de ver un número tendremos que ver también el número de veces que
ha salido.
3-Crear excepciones propias si lo crees necesario.
------MENÚ------
1) Ver pares
2)Ver impares
3)Ver primos
4)Ver números que no salieron
5)Salir
 */


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Ledo chupamela");

        Random random = new Random();
        ArrayList<Integer> numeros = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            numeros.add(random.nextInt(101));
        }

        boolean bandera = true;
        Scanner sc = new Scanner(System.in);
        while (bandera){
            mostrarMenu();
            int opcion = leerOpcion();
            switch (opcion){
                case 1:
                    ArrayList<Integer> listaNumerosPares= verPares(numeros);
                    System.out.println(listaNumerosPares);
                    break;
                case 2:
                    ArrayList<Integer> listaNumerosImpares = verImpares(numeros);
                    System.out.println(listaNumerosImpares);
                    break;
                case 3:
                    ArrayList<Integer> listaNumerosPrimos = verPrimos(numeros);
                    System.out.println(listaNumerosPrimos);
                    break;
                case 4:
                    HashMap<Integer, Integer> listaNumerosNoSalieron = verNumerosNoSalieron(numeros);
                    System.out.println(listaNumerosNoSalieron);
                    break;
                case 5:
                    System.out.println("Fin del programa");
                    bandera=false;
                    break;
            }
        }
    }
    public static void mostrarMenu(){
        System.out.println("1) Ver pares");
        System.out.println("2) Ver impares");
        System.out.println("3) Ver primos");
        System.out.println("4) Ver números que no salieron");
        System.out.println("5) Salir");
    }
    public static ArrayList<Integer> verPares(ArrayList<Integer> numeros){
        ArrayList<Integer> numerosPares = new ArrayList<>();
        System.out.println("Los numeros pares son:");
        for (Integer numero : numeros){
            if (numero%2==0){
                numerosPares.add(numero);
            }
        }
    return numerosPares;
    }
    public static ArrayList<Integer> verImpares(ArrayList<Integer> numeros){
        ArrayList<Integer> numerosImpares = new ArrayList<>();
        System.out.println("Los numeros impares son:");
        for (Integer numero : numeros){
            if (!(numero%2==0)){
                numerosImpares.add(numero);
            }
        }
        return numerosImpares;
    }
    public static ArrayList<Integer> verPrimos(ArrayList<Integer> numeros) {
        ArrayList<Integer> numerosPrimos = new ArrayList<>();
        System.out.println("Los numeros primos son:");
        for (Integer numero : numeros) {
            int contador = 0;
            for (int i=numero; i>0; i--){
                if (numero%i==0){
                    contador++;
                }
            }
            if (contador==2){
                numerosPrimos.add(numero);
            }
        }
        return numerosPrimos;
    }
    public static HashMap<Integer, Integer> verNumerosNoSalieron(ArrayList<Integer> numeros) {
        HashMap<Integer, Integer> numerosNoSalieron = new HashMap<>();
        for (Integer numero : numeros) {
            if(!(numerosNoSalieron.containsKey(numero))){
                numerosNoSalieron.put(numero, 1);
            }
            else{
                numerosNoSalieron.put(numero, numerosNoSalieron.get(numero)+1);
            }
        }
     return numerosNoSalieron;
    }
    public static int leerOpcion(){
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        try{
            opcion = sc.nextInt();
        }catch (Exception e){
            System.err.println("Error");
        }
        return opcion;
    }
}
