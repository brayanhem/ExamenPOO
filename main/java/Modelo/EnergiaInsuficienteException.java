package Modelo;

public class EnergiaInsuficienteException extends Exception {

    //Constructor que recibe el nombre del personaje sin energía.
    //Llama al constructor de Exception con un mensaje descriptivo
    //usando super().
    //nombrePersonaje El nombre del personaje que no tiene energía suficiente
    public EnergiaInsuficienteException(String nombrePersonaje) {
        // super() llama al constructor de la clase padre (Exception)
        // y le pasa el mensaje de error
        super("¡" + nombrePersonaje + " no tiene suficiente energía para atacar!");
    }
}
