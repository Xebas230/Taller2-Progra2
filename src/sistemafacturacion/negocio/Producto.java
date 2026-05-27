package sistemafacturacion.negocio;

public abstract class Producto {
    private String codigo;
    private String nombre;
    private int stock;
    private int stockMinimo;
    private double precio;

    public Producto(String codigo, String nombre, int stock, int stockMinimo, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
        this.precio = precio;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public int getStockMinimo() { return stockMinimo; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public void comprar(int cantidad) {
        if (cantidad > 0) stock += cantidad;
    }

    public int venderInventario(int cantidad) {
        if (cantidad > 0 && cantidad <= stock) {
            stock -= cantidad;
            return cantidad;
        }
        return 0;
    }

    public abstract double calcularVenta(int cantidad);
    public abstract String verificarEstado(); // Retorna alertas de caducidad o stock

    @Override
    public String toString() {
        return "ID: " + codigo + " | " + nombre + " | Stock: " + stock + " (Mín: " + stockMinimo + ") | Precio: $" + precio;
    }
}