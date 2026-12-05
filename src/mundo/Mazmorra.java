package mundo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import personaje.Personaje;
import personaje.Heroe;

/** Mazmorra: enfrenta a un equipo contra enemigos por rondas y guarda el historial. */
public class Mazmorra {
    public static final int MAX_RONDAS = 100;
    private String nombre;
    private Equipo equipo;
    private List<Personaje> enemigos;
    private List<RegistroCombate> historial = new ArrayList<>(); // composicion
    private int ronda = 0;
    private boolean finalizada = false;

    public Mazmorra(String nombre, Equipo equipo, List<Personaje> enemigos) {
        this.nombre = nombre;
        this.equipo = equipo;
        this.enemigos = new ArrayList<>(enemigos);
    }

    public String getNombre() { return nombre; }
    public int getRonda() { return ronda; }

    /** Termina cuando muere todo el equipo o todos los enemigos. */
    public boolean haTerminado() {
        return !equipo.hayVivos() || !hayEnemigosVivos() || ronda >= MAX_RONDAS;
    }

    /** Juega una ronda: primero atacan los personajes vivos, luego los enemigos vivos. */
    public void jugarRonda() {
        if (haTerminado()) {
            return;
        }
        ronda++;
        System.out.println("\n--- Ronda " + ronda + " ---");
        for (Heroe p : equipo.getMiembros()) {
            Personaje objetivo = primerEnemigoVivo();
            if (p.estaVivo() && objetivo != null) {
                combatir(p, objetivo);
            }
        }
        for (Personaje e : enemigos) {
            Heroe objetivo = primerHeroeVivo();
            if (e.estaVivo() && objetivo != null) {
                combatir(e, objetivo);
            }
        }
    }

    /** Un ataque entre dos combatientes usando el tipo base (sin instanceof ni casting). */
    public void combatir(Personaje atacante, Personaje objetivo) {
        int dano = atacante.atacar(objetivo);
        historial.add(new RegistroCombate(ronda, atacante.getNombre(), objetivo.getNombre(), dano));
        System.out.println(atacante.getNombre() + " ataca a " + objetivo.getNombre() + ": " + dano
                + " de dano -> " + objetivo.getNombre() + " queda con " + objetivo.getVidaActual());
        if (!objetivo.estaVivo()) {
            System.out.println("*** " + objetivo.getNombre() + " ha sido eliminado ***");
        }
    }

    /** Juega rondas hasta terminar y luego finaliza. */
    public void ejecutar() {
        while (!haTerminado()) {
            jugarRonda();
        }
        finalizar();
    }

    /** Al terminar se disuelve el equipo (los personajes no se eliminan). */
    public void finalizar() {
        if (!finalizada) {
            finalizada = true;
            equipo.disolver();
        }
    }

    /** Historial de solo lectura. */
    public List<RegistroCombate> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    private boolean hayEnemigosVivos() {
        return primerEnemigoVivo() != null;
    }

    private Personaje primerEnemigoVivo() {
        for (Personaje e : enemigos) {
            if (e.estaVivo()) {
                return e;
            }
        }
        return null;
    }

    private Heroe primerHeroeVivo() {
        for (Heroe p : equipo.getMiembros()) {
            if (p.estaVivo()) {
                return p;
            }
        }
        return null;
    }
}
