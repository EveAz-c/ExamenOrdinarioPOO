package objetos;

import personaje.Heroe;

/** Objeto que se guarda en un inventario. */
public abstract class Objeto {
    protected String nombre;
    protected int peso;

    public Objeto(String nombre, int peso) {
        this.nombre = nombre;
        this.peso = peso;
    }

    public String getNombre() { return nombre; }
    public int getPeso() { return peso; }

    /** Cada tipo de objeto se usa de forma distinta. */
    public abstract void usar(Heroe personaje);

    @Override
    public String toString() {
        return nombre + " (peso " + peso + ")";
    }
}
