package Personajes;

import Maestros.IMaestroFuego;
import Modelo.EnergiaInsuficienteException;
import Modelo.MaestroUnElemento;

public class Zuko extends MaestroUnElemento implements IMaestroFuego {

    // Zuko puede redirigir rayos (técnica que aprendio de Iroh)
    private boolean puedeRedirigirRayos;

    // Constructor
    public Zuko(String nombre, String nacion, int energia, boolean puedeRedirigirRayos) {
        super(nombre, nacion, energia, "Fuego");
        this.puedeRedirigirRayos = puedeRedirigirRayos;
    }

   //En este metodo se lanza la excepcion
    public void atacar() throws EnergiaInsuficienteException {
        // Verificamos si tiene suficiente energía antes de atacar
        if (this.energia < 10) {
            throw new EnergiaInsuficienteException(this.nombre);
        }

        System.out.println("" + nombre + " lanza bolas de fuego con sus puños!");
        consumirEnergia(10);
        System.out.println("   (Energía restante: " + energia + ")");
    }


    public void controlarFuego() {
        System.out.println("" + nombre + " controla las llamas de alreddor");
    }

    //Habilidad especial: redirigir rayos(esta no se pidio la agregue yo)
    public void redirigirRayo() {
        if (puedeRedirigirRayos) {
            System.out.println("⚡ " + nombre + " redirige el rayo!");
            consumirEnergia(20); // técnica muy poderosa
        } else {
            System.out.println(nombre + " aún no domina la redirección de rayos.");
        }
    }

    public String serializar() {
        return "Maestro;Zuko;" + nombre + ";" + nacion + ";" + energia + ";" + elemento + ";" + puedeRedirigirRayos;
    }

    public boolean isPuedeRedirigirRayos() {
        return puedeRedirigirRayos;
    }
}
