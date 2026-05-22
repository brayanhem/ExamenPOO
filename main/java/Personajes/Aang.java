package Personajes;

import Maestros.IMaestroAgua;
import Maestros.IMaestroAire;
import Maestros.IMaestroFuego;
import Maestros.IMaestroTierra;
import Modelo.EnergiaInsuficienteException;
import Modelo.Personaje;

public class Aang extends Personaje 
    implements IMaestroAgua, IMaestroTierra, IMaestroFuego, IMaestroAire {

    // Aang puede entrar en Estado Avatar
    private boolean enEstadoAvatar;

    public Aang(String nombre, String nacion, int energia) {
        super(nombre, nacion, energia, "Avatar");
        this.enEstadoAvatar = false;
    }

    //En este metodo se lanza la excepcion
    public void atacar() throws EnergiaInsuficienteException {
        // Verificamos si tiene suficiente energía antes de atacar
        if (this.energia < 10) {
            throw new EnergiaInsuficienteException(this.nombre);
        }

        if (enEstadoAvatar) {
            System.out.println(" ESTADO AVATAR " + nombre + " ahora tiene el poder de los 4 elementos!");
            consumirEnergia(30); // el estado Avatar consume mas energia que los ataques nomrale
        } else {
            System.out.println("" + nombre + " combina aire y agua para atacar con tornado!");
            consumirEnergia(10);
        }
        System.out.println("   (Energía restante: " + energia + ")");
    }

    public void controlarAgua() {
        System.out.println("" + nombre + " controla el agua (aprendido de Katara).");
    }

    public void controlarTierra() {
        System.out.println("🪨 " + nombre + " controla la tierra (aprendido de Toph).");
    }

    public void controlarFuego() {
        System.out.println("" + nombre + " controla el fuego (aprendido de Zuko).");
    }

    public void controlarAire() {
        System.out.println("" + nombre + " controla el aire.");
    }

    public void activarEstadoAvatar() {
        this.enEstadoAvatar = true;
        System.out.println("¡" + nombre + " tiene el Estado Avatar");
    }

    public String serializar() {
        return "Avatar;" + nombre + ";" + nacion + ";" + energia + ";" + enEstadoAvatar;
    }

    public boolean isEnEstadoAvatar() { return enEstadoAvatar; }
}
