package Personajes;

import Maestros.IMaestroTierra;
import Modelo.EnergiaInsuficienteException;
import Modelo.MaestroUnElemento;

public class Toph extends MaestroUnElemento implements IMaestroTierra {

    // Toph puede doblar metal (habilidad única)
    private boolean puedeDoblarMetal;

    // Constructor
    public Toph(String nombre, String nacion, int energia, boolean puedeDoblarMetal) {
        super(nombre, nacion, energia, "Tierra");
        this.puedeDoblarMetal = puedeDoblarMetal;
    }

    //En este metodo lanzamos la excepcion
    public void atacar() throws EnergiaInsuficienteException {
        // Verificamos si tiene suficiente energía antes de atacar
        if (this.energia < 10) {
            throw new EnergiaInsuficienteException(this.nombre);
        }

        System.out.println("" + nombre + " lanza enormes rocas con sus pies!");
        consumirEnergia(10);
        System.out.println("   (Energía restante: " + energia + ")");
    }

    public void controlarTierra() {
        System.out.println("" + nombre + " hace temblar la tierra.");
    }

     // Habilidad exclusiva de Toph: doblar metal(No se pidio la agregue yo)
    public void doblarMetal() {
        if (puedeDoblarMetal) {
            System.out.println("" + nombre + " dobla el metal como si fuera arcilla");
            consumirEnergia(15); // requiere más energía
        } else {
            System.out.println(nombre + " aún no domina el doblar metal.");
        }
    }

    public String serializar() {
        return "Maestro;Toph;" + nombre + ";" + nacion + ";" + energia + ";" + elemento + ";" + puedeDoblarMetal;
    }

    public boolean isPuedeDoblarMetal() {
        return puedeDoblarMetal;
    }
}
