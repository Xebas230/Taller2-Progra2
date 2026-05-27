package sistemafacturacion.negocio;

public class ProductoNoPerecedero extends Producto {

    public ProductoNoPerecedero(String codigo, String nombre, int stock, int stockMinimo, double precio) {
        super(codigo, nombre, stock, stockMinimo, precio);
    }

    @Override
    public double calcularVenta(int cantidad) {
        return getPrecio() * cantidad;
    }

    @Override
    public String verificarEstado() {
        if (getStock() <= getStockMinimo()) {
            return "ALERTA: Reponer inventario urgentemente. Stock mínimo alcanzado.";
        }
        return "Estado: Stock Suficiente";
    }

    @Override
    public String toString() {
        return super.toString() + " [No Perecedero / Insumo]";
    }
}
