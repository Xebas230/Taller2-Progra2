package sistemafacturacion.negocio;
import java.time.LocalDate;

public class ProductoPerecedero extends Producto {
    private LocalDate fechaCaducidad;

    public ProductoPerecedero(String codigo, String nombre, int stock, int stockMinimo, double precio, String fechaCaducidad) {
        super(codigo, nombre, stock, stockMinimo, precio);
        this.fechaCaducidad = LocalDate.parse(fechaCaducidad);
    }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    @Override
    public double calcularVenta(int cantidad) {
        return getPrecio() * cantidad;
    }

    @Override
    public String verificarEstado() {
        if (LocalDate.now().isAfter(fechaCaducidad)) {
            return "ALERTA CRÍTICA: ¡PRODUCTO VENCIDO! (" + fechaCaducidad + ")";
        } else if (LocalDate.now().plusDays(5).isAfter(fechaCaducidad)) {
            return "ADVERTENCIA: Próximo a caducar en menos de 5 días (" + fechaCaducidad + ")";
        }
        if (getStock() <= getStockMinimo()) {
            return "ALERTA: Stock por debajo del mínimo permitido.";
        }
        return "Estado: Óptimo";
    }

    @Override
    public String toString() {
        return super.toString() + " [Perecedero - Vence: " + fechaCaducidad + "]";
    }
}
