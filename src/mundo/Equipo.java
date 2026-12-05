package mundo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import personaje.Heroe;

/** Equipo de hasta 3 personajes (agregacion: los personajes existen sin el equipo). */
public class Equipo {
    public static final int MAX_MIEMBROS = 3;
    private String nombre;
    private List<Heroe> miembros = new ArrayList<>();

    public Equipo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    /** Agrega un personaje. Si estaba en otro equipo, primero sale de ese. */
    public void agregar(Heroe p) {
        if (miembros.contains(p)) {
            return;
        }
        if (miembros.size() >= MAX_MIEMBROS) {
            throw new EquipoLlenoException("El equipo " + nombre + " ya tiene "
                    + MAX_MIEMBROS + " personajes; no se puede agregar a " + p.getNombre());
        }
        if (p.getEquipo() != null) {
            p.getEquipo().quitar(p);
        }
        miembros.add(p);
        p.setEquipo(this);
    }

    public void quitar(Heroe p) {
        if (miembros.remove(p)) {
            p.setEquipo(null);
        }
    }

    /** Deja a todos sin equipo; los personajes siguen existiendo. */
    public void disolver() {
        for (Heroe p : miembros) {
            p.setEquipo(null);
        }
        miembros.clear();
    }

    public List<Heroe> getMiembros() {
        return Collections.unmodifiableList(miembros);
    }

    public boolean hayVivos() {
        for (Heroe p : miembros) {
            if (p.estaVivo()) {
                return true;
            }
        }
        return false;
    }
}
