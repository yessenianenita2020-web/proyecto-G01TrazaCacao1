package ec.edu.uagraria.trazacacao.servicio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventarioTest {

    @Test
    void debeIniciarSinRegistros() {
        Inventario inventario = new Inventario();
        assertTrue(inventario.registros().isEmpty());
    }

    @Test
    void debeRegistrarUnArticulo() {
        Inventario inventario = new Inventario();
        inventario.registrar(new ItemInventario("CAC-001", "Cacao seco", "Cacao", 50));

        assertEquals(1, inventario.registros().size());
        assertEquals("CAC-001", inventario.registros().get(0).codigo());
    }

    @Test
    void noDebePermitirCodigosDuplicados() {
        Inventario inventario = new Inventario();
        inventario.registrar(new ItemInventario("CAC-001", "Cacao seco", "Cacao", 50));

        assertThrows(IllegalArgumentException.class, () ->
                inventario.registrar(new ItemInventario("CAC-001", "Otro cacao", "Cacao", 20)));
    }

    @Test
    void debeSumarCantidadesPorTipo() {
        Inventario inventario = new Inventario();
        inventario.registrar(new ItemInventario("CAC-001", "Cacao seco", "Cacao", 50));
        inventario.registrar(new ItemInventario("CAC-002", "Cacao húmedo", "Cacao", 30));

        assertEquals(80, inventario.totalPorTipo().get("Cacao"));
    }

    @Test
    void debeDespacharEnOrdenDeLlegada() {
        Inventario inventario = new Inventario();
        ItemInventario primero = new ItemInventario("CAC-001", "Cacao seco", "Cacao", 50);
        ItemInventario segundo = new ItemInventario("INS-002", "Sacos", "Insumo", 20);
        inventario.registrar(primero);
        inventario.registrar(segundo);
        inventario.encolarDespacho("CAC-001");
        inventario.encolarDespacho("INS-002");

        assertEquals(primero, inventario.despacharSiguiente());
        assertEquals(1, inventario.pendientesDespacho().size());
        assertEquals(segundo, inventario.despacharSiguiente());
        assertNull(inventario.despacharSiguiente());
    }
}
