package ec.edu.uagraria.trazacacao;

import ec.edu.uagraria.trazacacao.servicio.Inventario;
import ec.edu.uagraria.trazacacao.servicio.ItemInventario;

public class DemoTaller7 {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        inventario.registrar(new ItemInventario("CAC-001", "Cacao seco", "Cacao", 120));
        inventario.registrar(new ItemInventario("FER-002", "Fermentador", "Equipo", 8));
        inventario.registrar(new ItemInventario("INS-003", "Sacos", "Insumo", 75));
        inventario.registrar(new ItemInventario("CAC-004", "Cacao húmedo", "Cacao", 95));

        System.out.println("=== TRAZACACAO: JAVA COLLECTIONS FRAMEWORK ===");

        System.out.println("\n1. LIST - Registros del inventario:");
        inventario.registros().forEach(System.out::println);

        System.out.println("\n2. SET - Códigos únicos:");
        System.out.println(inventario.codigosUnicos());

        System.out.println("\n3. MAP - Cantidad total por tipo:");
        inventario.totalPorTipo().forEach((tipo, total) ->
                System.out.println(tipo + ": " + total));

        System.out.println("\n4. COMPARATOR - Ordenados por cantidad (mayor a menor):");
        inventario.ordenadosPorCantidad().forEach(System.out::println);

        System.out.println("\n5. QUEUE - Cola de despacho:");
        inventario.encolarDespacho("CAC-001");
        inventario.encolarDespacho("INS-003");
        System.out.println("Pendientes: " + inventario.pendientesDespacho());
        System.out.println("Despachado: " + inventario.despacharSiguiente());
        System.out.println("Restantes: " + inventario.pendientesDespacho());
    }
}
