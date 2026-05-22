package Personajes;

import Modelo.EnergiaInsuficienteException;
import Modelo.Personaje;

public class Sokka extends Personaje {

    // Atributo específico de Sokka: su arma característica
    private String arma;

    public Sokka(String nombre, String nacion, int energia, String arma) {
        // Llamamos al constructor de Personaje
        // "Guerrero" es el tipo para identificarlo en el archivo guardado
        super(nombre, nacion, energia, "Guerrero");
        this.arma = arma;
    }

    //En este metodo se lanza la excepcion
    public void atacar() throws EnergiaInsuficienteException {
        // Verificamos si tiene suficiente energía antes de atacar
        if (this.energia < 10) {
            // Lanzamos nuestra excepción personalizada con "throw new"
            throw new EnergiaInsuficienteException(this.nombre);
        }

        // Si tiene energía suficiente ataca
        System.out.println("" + nombre + " lanza su " + arma + "!");
        consumirEnergia(10); // atacar cuesta 10 puntos de energía
        System.out.println("   (Energía restante: " + energia + ")");
    }

    public String serializar() {
        return "Guerrero;" + nombre + ";" + nacion + ";" + energia + ";" + arma;
    }

    public String getArma() { return arma; }
}
