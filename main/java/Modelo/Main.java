package Modelo;

import Personajes.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    // Lista donde guardamos todos los personajes creados en esta sesión
    private static List<Personaje> personajes = new ArrayList<>();

    // Scanner para leer lo que escribe el usuario en la consola
    private static Scanner scanner = new Scanner(System.in);

    // Main
    public static void main(String[] args) {
        // Al iniciar, intentamos cargar datos guardados anteriormente
        System.out.println("");
        personajes = GestorArchivos.cargar();

        // Mostramos el menú en bucle hasta que el usuario elija Salir
        boolean continuar = true;
        while (continuar) {
            continuar = mostrarMenu();
        }

        scanner.close();
        System.out.println(" ");
    }

    // MENÚ PRINCIPAL

    //Muestra el menú y procesa la opción elegida.
    //false si el usuario eligió Guardar y Salir, true en caso contrario

    private static boolean mostrarMenu() {
        System.out.println("\n MENU");
        System.out.println("  1. Crear Personaje");
        System.out.println("  2. Ver todos los personajes");
        System.out.println("  3. Hacer atacar a un personaje");
        System.out.println("  4. Recuperar energía de un personaje");
        System.out.println("  5. Guardar y Salir");
        System.out.println("");
        System.out.print("Elige una opción: ");

        String opcion = scanner.nextLine().trim();

        switch (opcion) {
            case "1": crearPersonaje();          return true;
            case "2": verPersonajes();            return true;
            case "3": hacerAtacar();              return true;
            case "4": recuperarEnergia();         return true;
            case "5": guardarYSalir();            return false;
            default:
                System.out.println(" Opción inválida. Intenta de nuevo.");
                return true;
        }
    }

    // OPCIÓN 1: CREAR PERSONAJE
    private static void crearPersonaje() {
        System.out.println("\n-CREA TU PERSONAJE");
        System.out.println("  1. Guerrero (como si fueras Sokka)");
        System.out.println("  2. Maestro del Agua (como si fuereas Katara)");
        System.out.println("  3. Maestro de la Tierra (como si fueras Toph)");
        System.out.println("  4. Maestro del Fuego (como si fueras Zuko)");
        System.out.println("  5. Avatar (como si fueras Aang)");
        System.out.print("Tipo de personaje: ");

        String tipo = scanner.nextLine().trim();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Nación: ");
        String nacion = scanner.nextLine().trim();

        System.out.print("Energía inicial (número): ");
        int energia = leerEntero();

        // Dependiendo del tipo, creamos el objeto correspondiente
        // todos se guardan como "Personaje" en la lista
        Personaje nuevo = null;

        switch (tipo) {
            case "1": {
                System.out.print("Arma de " + nombre + ": ");
                String arma = scanner.nextLine().trim();
                nuevo = new Sokka(nombre, nacion, energia, arma);
                break;
            }
            case "2":
                nuevo = new Katara(nombre, nacion, energia);
                break;
            case "3": {
                System.out.print("¿Puede doblar metal? (s/n): ");
                boolean metal = scanner.nextLine().trim().equalsIgnoreCase("s");
                nuevo = new Toph(nombre, nacion, energia, metal);
                break;
            }
            case "4": {
                System.out.print("¿Puede redirigir rayos? (s/n): ");
                boolean rayo = scanner.nextLine().trim().equalsIgnoreCase("s");
                nuevo = new Zuko(nombre, nacion, energia, rayo);
                break;
            }
            case "5":
                nuevo = new Aang(nombre, nacion, energia);
                break;
            default:
                System.out.println(" Tipo inválido.");
                return;
        }

        personajes.add(nuevo);
        System.out.println("\n Personaje creado:");
        nuevo.presentarse();
    }

    // OPCIÓN 2: VER PERSONAJES
    private static void verPersonajes() {
        if (personajes.isEmpty()) {
            System.out.println("\nNo hay personajes creados aún.");
            return;
        }

        System.out.println("\nPERSONAJES");
        for (int i = 0; i < personajes.size(); i++) {
            System.out.println("\n" + (i + 1) + "");

            personajes.get(i).presentarse();
        }
    }

    // OPCIÓN 3: HACER ATACAR
    private static void hacerAtacar() {
        if (personajes.isEmpty()) {
            System.out.println("\nNo hay personajes. Crea uno primero.");
            return;
        }

        verPersonajes();
        System.out.print("\n¿Cuál personaje atacará? (número): ");
        int indice = leerEntero() - 1;

        if (indice < 0 || indice >= personajes.size()) {
            System.out.println(" Número inválido.");
            return;
        }

        Personaje atacante = personajes.get(indice);
        System.out.println("\n" + atacante.getNombre() + " va a atacar");

        try {
            atacante.atacar();

        } catch (EnergiaInsuficienteException e) {
            // Se caputara la excepción si no tiene energía suficiente
            System.out.println("¡El maestro necesita descansar y meditar!");
            System.out.println("   Detalle: " + e.getMessage());
        }
    }


    // OPCIÓN 4: RECUPERAR ENERGÍA
    private static void recuperarEnergia() {
        if (personajes.isEmpty()) {
            System.out.println("\n No hay personajes.");
            return;
        }

        verPersonajes();
        System.out.print("\n¿Cuál personaje recuperará energía? (número): ");
        int indice = leerEntero() - 1;

        if (indice < 0 || indice >= personajes.size()) {
            System.out.println(" Número inválido.");
            return;
        }

        System.out.print("¿Cuánta energía recuperar?: ");
        int cantidad = leerEntero();

        personajes.get(indice).recuperarEnergia(cantidad);
        System.out.println(" " + personajes.get(indice).getNombre() +
                " ahora tiene " + personajes.get(indice).getEnergia() + " de energía.");
    }

    // OPCIÓN 6: GUARDAR Y SALIR
    private static void guardarYSalir() {
        System.out.println("\n Guardando todos los personajes...");
        GestorArchivos.guardar(personajes);
    }

    // Metodo que apoya con leer un entero del teclado de forma segura

    /**
     * Lee un número entero del usuario.
     * Si escribe texto que no es número, pide que intente de nuevo.
     * 
     * Regresara el entero ingresado
     */
    private static int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print(" Por favor escribe un número válido: ");
            }
        }
    }
}
