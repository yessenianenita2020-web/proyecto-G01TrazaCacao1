package ec.edu.uagraria.trazacacao.servicio;

/**
 * Representa un artículo registrado en el inventario.
 */
public record ItemInventario(String codigo, String nombre, String tipo, int cantidad) {
    public ItemInventario {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("El tipo es obligatorio.");
        }
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
    }
}
