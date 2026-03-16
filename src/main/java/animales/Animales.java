package animales;

import java.util.ArrayList;
import java.util.Scanner;

public class Animales {

    public static ArrayList<Animal> animales = new ArrayList();
    static Scanner teclado = new Scanner(System.in);
    static String opcion;

    public static void main(String[] args) {
        do {
            opcion = cargarMenu();
            switch (opcion) {
                case "1":
                    altas();
                    break;
                case "2":
                    bajas();
                    break;
                case "3":
                    listar();
                    break;
                case "4":
                    gastoMensual();
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Opción inválida, vuelva a intentarlo");
            }

        } while (!opcion.equals("0"));

    }

    static String cargarMenu() {
        System.out.println("\n1. Alta animal");
        System.out.println("2. Baja animal");
        System.out.println("3. Listar animales");
        System.out.println("4. Calcular gasto total mensual");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
        opcion = teclado.nextLine();
        return opcion;
    }

    static void altas() {
        String especie;
        boolean vacunado;
        String tamano;
        double cA;
        double cV;

        System.out.println("ID: ");
        String id = teclado.nextLine();
        System.out.println("NOMBRE: ");
        String nombre = teclado.nextLine();
        System.out.println("EDAD: ");
        int edad = teclado.nextInt();
        teclado.nextLine();
        System.out.println("VACUNADO? (S/N)");

        if (teclado.nextLine().equals("S")) {
            vacunado = true;
        } else {
            vacunado = false;
        }
        System.out.println("COSTE DIARIO DEL ALIMENTO: ");
        cA = teclado.nextDouble();
        teclado.nextLine();
        
        if (id.startsWith("P") || id.startsWith("p")) {
            especie = "perro";
            System.out.println("TAMAÑO: (PEQUEÑO/MEDIANO/GRANDE)");
            tamano = teclado.nextLine();
            Perro p = new Perro(id, especie, nombre, edad, vacunado, tamano, cA);
            animales.add(p);
        } else if (id.startsWith("G") || id.startsWith("g")) {
            especie = "gato";
            System.out.println("COSTE VETERINARIO: ");
            cV = teclado.nextDouble(); 
            teclado.nextLine();
            Gato g = new Gato(id, especie, nombre, edad, vacunado, cV, cA);
            animales.add(g);
        }
    }

    static void bajas() {
        System.out.println("ID DEL ANIMAL A BORRAR: ");
        String baja = teclado.nextLine();
        for(Animal a: animales){
            if(a.getId().equals(baja))  animales.remove(a);
            else System.out.println("No se ha encontrado el animal");
        }
    }

    static void listar() {
        System.out.println("LISTADO DE ANIMALES:");
        for(Animal a: animales){
            System.out.println(a.toString()); 
        }

    }

    static void gastoMensual() {
        double gasto = 0;
        for(Animal a: animales){
            gasto += a.calcularCosteMensual();
        }
        System.out.println("El coste mensual total es: " + gasto);
    }
}
