package Modelo;

public class DatosInvalidosException extends Exception {
    //Constructor con mensaje descriptivo sobre qué dato es inválido.
     //para elmensaje Descripción del problema encontrado
    public DatosInvalidosException(String mensaje) {
        super("Dato inválido en archivo: " + mensaje);
    }
}
