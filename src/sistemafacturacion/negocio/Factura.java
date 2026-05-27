package sistemafacturacion.negocio;
import java.time.LocalDate;

public class Factura {
    private static final double IVA = 0.15;
    private static int totalFacturas = 0;
    private static final int MAX = 20;

    private int numFactura;
    private LocalDate fecha;
    private Cliente cliente;
    private double total;
    private Producto productos[];
    private int numProductos;
    private double subTotal;
    private double iva;

    public Factura(Cliente cliente){
        this.numFactura = ++totalFacturas;
        this.cliente = cliente;
        this.total = 0;
        this.fecha = LocalDate.now();
        this.productos = new Producto[MAX];
        this.numProductos = 0;
    }

    public int getNumFactura() { return numFactura; }
    public Cliente getCliente() { return cliente; }

    public void agregarProducto(Producto producto){
        if(numProductos < MAX )
            productos[numProductos++] = producto;
        else{
            System.out.println("Límite de artículos alcanzado en la factura.");
        }
    }

    private void calcularSubTotal(){
        subTotal = 0;
        for(int i = 0; i < numProductos; i++){
            subTotal += productos[i].calcularVenta(productos[i].getStock());
        }
    }

    public void calcularTotal(){
        calcularSubTotal();
        iva = subTotal * IVA;
        total = subTotal + iva;
    }

    @Override
    public String toString(){
        String sb = "Factura N°: " + numFactura + " | Fecha: " + fecha + "\nCliente: " + cliente.getNombre() + " (" + cliente.getCedula() + ")\n";
        sb += "Código\tArtículo\tCant.\tP.Unit\tTotal\n";
        for(int i = 0; i < numProductos; i++){
            sb += productos[i].getCodigo() + "\t" + productos[i].getNombre() + "\t" +
                    productos[i].getStock() + "\t" + productos[i].getPrecio() + "\t" +
                    productos[i].calcularVenta(productos[i].getStock()) + "\n";
        }
        sb += "---------------------------------------\n";
        sb += "Subtotal: $" + subTotal + "\nIVA (15%): $" + iva + "\nTOTAL A PAGAR: $" + total;
        return sb;
    }
}
