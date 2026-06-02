package CentroLogistico;

/*
Contexto: Vais a diseñar el software para una cinta transportadora de un centro
 de mensajería. Entran paquetes, se revisan y, si son válidos, se marcan como
 listos para envío. Si pesan demasiado, se rechazan.
Requisitos de Arquitectura:
El POJO: Cread una clase para representar el Paquete.
Todo paquete tiene un código de seguimiento (String alfanumérico), un destino (String) y un peso en kg (double).
Las Constantes y Estado Global: En la clase gestora del centro logístico,
debe existir un límite máximo de peso permitido (fijado inamoviblemente en 25.5 kg).
Además, la empresa nos exige saber, sin importar cuántos centros logísticos instanciemos,
cuántos paquetes han sido rechazados a nivel global (propiedad de clase).
Estructuras de Datos: * Los paquetes que van llegando se amontonan en una cola de espera.
Usad un ArrayList de paquetes.
Los paquetes aprobados deben guardarse en un registro de paquetes listos para salir.
La empresa prohíbe terminantemente que haya códigos de seguimiento duplicados en este registro.
Usad la estructura de datos más óptima para garantizar que no haya duplicados
basándoos en el código de seguimiento (sobrescribid lo que sea necesario en el POJO).
Excepciones: Cread una excepción propia (Checked) llamada PaqueteSobrepesoException.
Flujo y Bucles: * Debe haber un comportamiento que, mediante un bucle while, vaya sacando
y procesando paquetes de la cola de espera hasta que quede vacía.
Si el paquete supera la constante de peso, se lanza la excepción, se captura ahí mismo,
se suma 1 al contador global de rechazados y el bucle sigue con el siguiente paquete.
Cread otro proceso que, usando un bucle foreach, imprima por pantalla los datos de todos
los paquetes aprobados y listos para enviar.*/


import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Centro Logistico");
        Gestora gestora = new Gestora("Centro Logistico");
        ArrayList<Paquete> paquetes = new ArrayList<>();
        paquetes.add(new Paquete("123456789", "Madrid", 30));
        paquetes.add(new Paquete("123456789", "Barcelona", 25.5));
        paquetes.add(new Paquete("123456788", "Sevilla", 15.5));
        paquetes.add(new Paquete("123456787", "Valencia", 12.5));
        paquetes.add(new Paquete("123456786", "Zaragoza", 20.5));
        paquetes.add(new Paquete("123456785", "Murcia", 10.5));
        paquetes.add(new Paquete("123456784", "Bilbao", 15.5));
        HashSet<Paquete> paquetesAprobados = new HashSet<>();


        boolean bandera = true;
        while (bandera){
            int opcion = 0;
            System.out.println("Que opcion deseas?");
            System.out.println("1) aprobar el siguiente paquete");
            System.out.println("2) Ver paquetes aprobados");
            System.out.println("3) Ver numeros de paquetes rechazados");
            System.out.println("4) Salir");
            try{
                opcion=sc.nextInt();
            }catch (Exception e){
                System.err.println("Opcion no valida");
                sc.nextLine();
            }

            switch (opcion){
                case 1:
                    try{
                        paquetesAprobados.add(gestora.validarPaquete2(quitarPaquete(paquetes)));
                    }catch (PaqueteSobrepesoException e){
                        System.err.println("El paquete es demasiado pesado");
                    }catch (IndexOutOfBoundsException e){
                        System.err.println("No hay paquetes en la cola");
                    }
                    break;
                case 2:
                    System.out.println(paquetesAprobados);
                    break;
                case 3:
                    System.out.println("Número de paquetes rechazados: "+Gestora.getCantidadPaquetesRechazados());
                    break;
                case 4:
                    bandera=false;
                    break;
            }
        }





    }

    public static Paquete quitarPaquete(ArrayList<Paquete> paquetes) throws IndexOutOfBoundsException{
        if (paquetes.isEmpty()){
            throw new IndexOutOfBoundsException("No hay paquetes en la cola");
        }
        Paquete paquete = paquetes.get(0);
        paquetes.remove(0);
        return paquete;
    }
}
