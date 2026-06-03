package EjercicioParaExamen;


import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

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
public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando el programa");
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        ArrayList<Numeros> numeros = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            Numeros numero= new Numeros(random.nextInt(100));
            numeros.add(numero);
        }
        boolean bandera = true;
        try{
            while (bandera){
                int opcion;
                System.out.println("Que opcion deseas?");
                System.out.println("1) Ver pares");
                System.out.println("2) Ver impares");
                System.out.println("3) Ver primos");
                System.out.println("4)Ver numeros que no salieron");
                System.out.println("5)Salir");
                opcion = sc.nextInt();
                ArrayList<Integer> numerosPares = new ArrayList<>();
                ArrayList<Integer> numerosImpares = new ArrayList<>();
                ArrayList<Integer> numerosPrimos = new ArrayList<>();
                ArrayList<Integer> numerosNoSalieron = new ArrayList<>();
                switch (opcion){
                    case 1:
                        System.out.println("Los numeros pares son:");
                        for (Numeros numero : numeros) {
                            if (numero.numero%2==0){
                                System.out.println(numero);
                                numerosPares.add(numero.numero);
                                numero.cantidad++;
                            }
                        }
                        break;
                    case 2:
                        System.out.println("Los numeros impares son:");
                        for (Numeros numero : numeros) {
                            if (numero.numero%2!=0){
                                System.out.println(numero);
                                numerosImpares.add(numero.numero);
                                numero.cantidad++;
                            }
                        }
                        break;
                    case 3:
                        System.out.println("Los numeros primos son:");
                        for (Numeros numero : numeros) {
                            for (int i = 2; i < numero.numero; i++) {
                                if (numero.numero % (i) != 0) {
                                    System.out.println(numero);
                                    numerosPrimos.add(numero.numero);
                                    numero.cantidad++;
                                }
                            }
                        }
                        break;
                    case 4:
                        break;
                    case 5:
                        bandera=false;
                        break;


                }
            }
        }catch (Exception e){
            System.out.println("Error");
        }

    }
}
