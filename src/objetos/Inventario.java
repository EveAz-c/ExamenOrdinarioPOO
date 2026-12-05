package objetos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Inventario con capacidad maxima de peso. */
public class Inventario {
    private int capacidadMaxima;
    private List<Objeto> objetos;

    public Inventario(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        this.objetos = new ArrayList<>();
    }

    public int getCapacidadMaxima() { return capacidadMaxima; }

    public int getPesoActual() {
        int total = 0;
        for (Objeto o : objetos) {
            total += o.getPeso();
        }
        return total;
    }

    /**
     * Agrega un objeto.
     * METODO SOBRECARGADO (1 de 2): agregar(Objeto).
     * @throws CapacidadExcedidaException si el objeto excede la capacidad
     */
    public void agregar(Objeto objeto) {
        if (getPesoActual() + objeto.getPeso() > capacidadMaxima) {
            throw new CapacidadExcedidaException("No cabe " + objeto.getNombre()
                    + ": peso actual " + getPesoActual() + " + " + objeto.getPeso()
                    + " supera la capacidad de " + capacidadMaxima);
        }
        objetos.add(objeto);
    }

    /**
     * Agrega varios objetos de una vez.
     * METODO SOBRECARGADO (2 de 2): agregar(List&lt;Objeto&gt;).
     */
    public void agregar(List<Objeto> lista) {
        for (Objeto o : lista) {
            agregar(o);
        }
    }

    public boolean quitar(Objeto objeto) {
        return objetos.remove(objeto);
    }

    public boolean contiene(Objeto objeto) {
        return objetos.contains(objeto);
    }

    /** Lista de solo lectura con el contenido. */
    public List<Objeto> listar() {
        return Collections.unmodifiableList(objetos);
    }

    /** Saca todos los objetos y los regresa (se usa cuando el personaje muere). */
    public List<Objeto> vaciar() {
        List<Objeto> sacados = new ArrayList<>(objetos);
        objetos.clear();
        return sacados;
    }

    @Override
    public String toString() {
        return objetos + " [" + getPesoActual() + "/" + capacidadMaxima + "]";
    }
}
