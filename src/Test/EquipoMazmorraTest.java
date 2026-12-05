package Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import mundo.*;
import org.junit.jupiter.api.Test;
import personaje.Arquero;
import personaje.Personaje;
import personaje.Guerrero;
import personaje.Mago;
import personaje.Orco;

class EquipoMazmorraTest {

    private final Mapa mapa = new Mapa();

    @Test
    void equipoRechazaAlCuartoMiembro() {
        Equipo e = new Equipo("A");
        e.agregar(new Guerrero("G1", 100, 1, 20, mapa, 10));
        e.agregar(new Guerrero("G2", 100, 1, 20, mapa, 10));
        e.agregar(new Guerrero("G3", 100, 1, 20, mapa, 10));
        assertThrows(EquipoLlenoException.class,
                () -> e.agregar(new Guerrero("G4", 100, 1, 20, mapa, 10)));
        assertEquals(3, e.getMiembros().size());
    }

    @Test
    void personajeCambiaDeEquipoYAlDisolverseSigueExistiendo() {
        Guerrero g = new Guerrero("Conan", 100, 1, 20, mapa, 10);
        Equipo a = new Equipo("A");
        Equipo b = new Equipo("B");
        a.agregar(g);
        b.agregar(g);
        assertEquals(0, a.getMiembros().size());
        assertSame(b, g.getEquipo());
        b.disolver();
        assertNull(g.getEquipo());
        assertTrue(g.estaVivo());
    }

    @Test
    void mazmorraRegistraAtacanteObjetivoYDano() {
        Equipo e = new Equipo("A");
        Guerrero g = new Guerrero("Conan", 100, 3, 20, mapa, 15);
        e.agregar(g);
        Orco orco = new Orco("Grog", 100, 3, 12);
        Mazmorra m = new Mazmorra("Cueva", e, List.<Personaje>of(orco));
        m.combatir(g, orco);
        RegistroCombate r = m.getHistorial().get(0);
        assertEquals("Conan", r.getAtacante());
        assertEquals("Grog", r.getObjetivo());
        assertEquals(21, r.getDano());
        assertThrows(UnsupportedOperationException.class, () -> m.getHistorial().clear());
    }

    @Test
    void mazmorraTerminaYDisuelveElEquipo() {
        Equipo e = new Equipo("A");
        Guerrero g = new Guerrero("Conan", 100, 3, 20, mapa, 15);
        Mago mg = new Mago("Merlin", 70, 4, 10, mapa, 12, 30);
        Arquero ar = new Arquero("Legolas", 80, 3, 15, mapa, 10, 6);
        e.agregar(g);
        e.agregar(mg);
        e.agregar(ar);
        Mazmorra m = new Mazmorra("Cueva", e, List.<Personaje>of(new Orco("Grog", 40, 1, 5)));
        m.ejecutar();
        assertTrue(m.haTerminado());
        assertEquals(0, e.getMiembros().size());
        assertTrue(g.estaVivo());
    }
}
