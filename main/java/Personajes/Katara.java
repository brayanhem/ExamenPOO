package Personajes;

import Maestros.IMaestroAgua;
import Modelo.EnergiaInsuficienteException;
import Modelo.MaestroUnElemento;

 public class Katara extends MaestroUnElemento implements IMaestroAgua {

    public Katara(String nombre, String nacion, int energia) {
        // Llamamos al constructor de MaestroUnElemento con "Agua" como elemento
        super(nombre, nacion, energia, "Agua");
    }

    //En este metodo se lanza la excepcion
    public void atacar() throws EnergiaInsuficienteException {
        // Verificamos si tiene suficiente energía antes de atacar
        if (this.energia < 10) {
            throw new EnergiaInsuficienteException(this.nombre);
        }

        System.out.println("" + nombre + " lanza un poderoso látigo de agua!");
        consumirEnergia(10);
        System.out.println("   (Energía restante: " + energia + ")");
    }

    public void controlarAgua() {
        System.out.println("" + nombre + " controla el flujo del agua");
    }
     //Habilidad especial de Katara: curación(esta habilidad no se pidio la agregue yo)
    public void curar(String objetivo) {
        System.out.println("" + nombre + " usa el agua del Oasis Espiritual para curar a " + objetivo + ".");
        recuperarEnergia(5); // curar también cansa un poco
    }

    public String serializar() {
        return "Maestro;Katara;" + nombre + ";" + nacion + ";" + energia + ";" + elemento;
    }
}
