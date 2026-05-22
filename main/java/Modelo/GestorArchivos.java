package Modelo;

import Personajes.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorArchivos {

    // Nombre del archivo donde guardamos los datos
    private static final String ARCHIVO = "personajes.txt";

    public static void guardar(List<Personaje> personajes) {
        // try-with-resources esto hace que Java cierre el archivo automáticamente al salir del bloque
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(ARCHIVO))) {

            for (Personaje p : personajes) {
                // Se llama al metodo serializar() de cada personaje
                // que convierte nos ayuda a convertir sus datos a una línea de texto
                escritor.write(p.serializar());
                escritor.newLine(); // salto de línea entre personajes
            }

            System.out.println("Personajes guardados exitosamente en '" + ARCHIVO + "'");

        } catch (IOException e) {
            // IOException ocurre cuando hay problemas con el archivo
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    // CARGAR
    public static List<Personaje> cargar() {
        List<Personaje> personajes = new ArrayList<>();

        // Se verifica si el archivo existe antes de intentar leerlo
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            System.out.println("No se encontró archivo de guardado. Empezando desde cero.");
            return personajes; // retorna lista vacía
        }

        try (BufferedReader lector = new BufferedReader(new FileReader(ARCHIVO))) {

            String linea;
            int numeroLinea = 0;

            // Leemos línea por línea hasta que readLine() devuelva null (fin de archivo)
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;
                linea = linea.trim(); // eliminamos espacios extra

                // Ignoramos líneas vacías
                if (linea.isEmpty()) continue;

                try {
                    // Se intenta reconstruir el personaje desde esta línea
                    Personaje p = deserializar(linea);
                    personajes.add(p);

                } catch (DatosInvalidosException e) {
                    // Si la línea tiene datos inválidos, mostramos aviso y continuamos
                    System.out.println("Línea " + numeroLinea + " ignorada: " + e.getMessage());
                }
            }

            System.out.println("Se cargaron " + personajes.size() + " personajes del archivo.");

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return personajes;
    }


    // DESERIALIZAR
    //Convierte una línea de texto de vuelta a un objeto Personaje.
    private static Personaje deserializar(String linea) throws DatosInvalidosException {
        // Dividimos la línea por el separador ";"
        String[] partes = linea.split(";");

        // El primer campo siempre es el tipo de personaje
        String tipo = partes[0];

        switch (tipo) {

            case "Guerrero": {
                // Formato esperado: Guerrero;nombre;nacion;energia;arma
                validarCampos(partes, 5, linea);

                String nombre = partes[1];
                String nacion = partes[2];
                int energia   = cambiarEnergia(partes[3], nombre);
                String arma   = partes[4];

                return new Sokka(nombre, nacion, energia, arma);
            }

            case "Maestro": {
                // Formato: Maestro;subtipo;nombre;nacion;energia;elemento[;extra]
                validarCampos(partes, 6, linea);

                String subtipo  = partes[1]; // "Katara", "Toph" o "Zuko"
                String nombre   = partes[2];
                String nacion   = partes[3];
                int energia     = cambiarEnergia(partes[4], nombre);
                // partes[5] es el elemento, pero lo ignoramos porque ya lo sabe el constructor

                switch (subtipo) {
                    case "Katara":
                        return new Katara(nombre, nacion, energia);
                    case "Toph": {
                        boolean metal = partes.length > 6 && Boolean.parseBoolean(partes[6]);
                        return new Toph(nombre, nacion, energia, metal);
                    }
                    case "Zuko": {
                        boolean rayo = partes.length > 6 && Boolean.parseBoolean(partes[6]);
                        return new Zuko(nombre, nacion, energia, rayo);
                    }
                    default:
                        throw new DatosInvalidosException("Subtipo de maestro desconocido: " + subtipo);
                }
            }

            case "Avatar": {
                // Formato: Avatar;nombre;nacion;energia;enEstadoAvatar
                validarCampos(partes, 4, linea);

                String nombre = partes[1];
                String nacion = partes[2];
                int energia   = cambiarEnergia(partes[3], nombre);

                return new Aang(nombre, nacion, energia);
            }

            default:
                throw new DatosInvalidosException("Tipo desconocido: " + tipo + " en línea: " + linea);
        }
    }

    /**
     * Verifica que la línea tenga suficientes campos.
     * Si no, lanza DatosInvalidosException.
     */
    private static void validarCampos(String[] partes, int minimo, String linea)
            throws DatosInvalidosException {
        if (partes.length < minimo) {
            throw new DatosInvalidosException(
                "Se esperaban " + minimo + " campos pero se encontraron " + partes.length +
                " en: " + linea
            );
        }
    }

    //Convierte el texto de energía a entero y valida que no sea negativo.
    private static int cambiarEnergia(String texto, String nombrePersonaje)
            throws DatosInvalidosException {
        try {
            int energia = Integer.parseInt(texto.trim());

            // Validacion: energía negativa -- excepción
            if (energia < 0) {
                throw new DatosInvalidosException(
                    "El personaje '" + nombrePersonaje + "' tiene energía negativa: " + energia
                );
            }

            return energia;

        } catch (NumberFormatException e) {
            // NumberFormatException ocurre si el texto no es un número válido
            throw new DatosInvalidosException(
                "Energía inválida para '" + nombrePersonaje + "': '" + texto + "' no es un número"
            );
        }
    }
}
