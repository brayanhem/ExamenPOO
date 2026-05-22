package Modelo;

public abstract class Personaje {

    protected String nombre;
    protected String nacion;
    protected int energia;  // puntos de energía
    protected String tipo;  // "Maestro" o "Guerrero", nos sirve para guardar en archivo

    public Personaje(String nombre, String nacion, int energia, String tipo) {
        this.nombre  = nombre;
        this.nacion  = nacion;
        this.energia = energia;
        this.tipo    = tipo;
    }

    public void presentarse() {
        System.out.println("---------------------------------");
        System.out.println("   " + nombre);
        System.out.println("  Nación: " + nacion);
        System.out.println("  Energía: " + energia);
        System.out.println("");
    }

    public void consumirEnergia(int cantidad) {
        this.energia -= cantidad;
        if (this.energia < 0) this.energia = 0; // no puede ser negativa
    }

    public void recuperarEnergia(int cantidad) {
        this.energia += cantidad;
        if (this.energia > 100) this.energia = 100;
    }

    public String getNombre()  { return nombre; }
    public String getNacion()  { return nacion; }
    public int    getEnergia() { return energia; }
    public String getTipo()    { return tipo; }


    public abstract void atacar() throws EnergiaInsuficienteException;

    public abstract String serializar();
}
