package ec.edu.uagraria.trazacacao.servicio;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Ejemplo de uso de List, Set, Map y Queue del Java Collections Framework.
 */
public class Inventario {
    private final List<ItemInventario> registros = new ArrayList<>();
    private final Set<String> codigos = new TreeSet<>();
    private final Map<String, Integer> cantidadesPorTipo = new TreeMap<>();
    private final Queue<ItemInventario> colaDespacho = new ArrayDeque<>();

    public void registrar(ItemInventario item) {
        if (item == null) {
            throw new IllegalArgumentException("El artículo no puede ser nulo.");
        }
        if (!codigos.add(item.codigo())) {
            throw new IllegalArgumentException("Ya existe un artículo con código: " + item.codigo());
        }
        registros.add(item);
        cantidadesPorTipo.merge(item.tipo(), item.cantidad(), Integer::sum);
    }

    public List<ItemInventario> registros() {
        return List.copyOf(registros);
    }

    public Set<String> codigosUnicos() {
        return Set.copyOf(codigos);
    }

    public Map<String, Integer> totalPorTipo() {
        return Map.copyOf(cantidadesPorTipo);
    }

    public List<ItemInventario> ordenadosPorCantidad() {
        return registros.stream()
                .sorted(Comparator.comparingInt(ItemInventario::cantidad).reversed()
                        .thenComparing(ItemInventario::nombre))
                .toList();
    }

    public void encolarDespacho(String codigo) {
        ItemInventario item = registros.stream()
                .filter(registro -> registro.codigo().equals(codigo))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No existe el código: " + codigo));
        colaDespacho.add(item);
    }

    public ItemInventario despacharSiguiente() {
        return colaDespacho.poll();
    }

    public List<ItemInventario> pendientesDespacho() {
        return List.copyOf(colaDespacho);
    }
}
