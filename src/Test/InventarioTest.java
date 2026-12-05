package Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import mundo.Mapa;
import objetos.Arma;
import objetos.CapacidadExcedidaException;
import objetos.Inventario;
import objetos.Pocion;
import org.junit.jupiter.api.Test;
import personaje.Guerrero;

class InventarioTest {

    @Test
    void inventarioRechazaObjetoQueExcedeCapacidad() {
        Inventario inv = new Inventario(10);
        inv.agregar(new Arma("Daga", 4, 3));
        assertThrows(CapacidadExcedidaException.class, () -> inv.agregar(new Arma("Martillo", 7, 10)));
        assertEquals(4, inv.getPesoActual());
    }

    @Test
    void agregarListaSumaTodosLosObjetos() {
        Inventario inv = new Inventario(10);
        inv.agregar(List.of(new Pocion("P1", 1, 10), new Pocion("P2", 1, 10)));
        assertEquals(2, inv.listar().size());
        assertEquals(2, inv.getPesoActual());
    }

    @Test
    void pocionNoExcedeVidaMaximaYSeConsume() {
        Guerrero g = new Guerrero("Conan", 100, 3, 20, new Mapa(), 15);
        Pocion p = new Pocion("Pocion", 1, 50);
        g.getInventario().agregar(p);
        g.recibirDano(20);              // vida 80
        g.usarObjeto(p);                // +50 pero tope 100
        assertEquals(100, g.getVidaActual());
        assertFalse(g.getInventario().contiene(p));
    }

    @Test
    void alMorirSusObjetosCaenAlSueloYElInventarioDejaDeExistir() {
        Mapa mapa = new Mapa();
        Guerrero g = new Guerrero("Conan", 50, 3, 20, mapa, 15);
        Arma espada = new Arma("Espada", 8, 6);
        g.getInventario().agregar(espada);
        g.recibirDano(50);
        assertFalse(g.tieneInventario());
        assertNull(g.getInventario());
        assertTrue(mapa.getObjetosEnSuelo().contains(espada));
    }
}
