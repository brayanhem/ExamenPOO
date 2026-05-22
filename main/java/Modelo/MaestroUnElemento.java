package Modelo;

public abstract class MaestroUnElemento extends Personaje {

    // Atributo extra que identifica qué elemento controla este maestro
    protected String elemento;

    public MaestroUnElemento(String nombre, String nacion, int energia, String elemento) {
        // super() llama al constructor de Personaje con los datos comunes
        super(nombre, nacion, energia, "Maestro");
        this.elemento = elemento;
    }

    public void presentarse() {
        System.out.println("--------------------------------");
        System.out.println(" " + nombre);
        System.out.println("  Nación: " + nacion);
        System.out.println("  Elemento: " + elemento);
        System.out.println("  Energía: " + energia);
        System.out.println("---------------------------------");
    }

    public String getElemento() {
        return elemento;
    }

}
