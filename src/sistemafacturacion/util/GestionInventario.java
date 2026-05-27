package sistemafacturacion.util;

import sistemafacturacion.negocio.*;
import java.util.ArrayList;
import java.util.List;

public class GestionInventario {
    private List<Cliente> clientes;
    private List<Producto> productos;
    private List<Factura> facturas;

    public GestionInventario(){
        clientes = new ArrayList<Cliente>();
        productos = new ArrayList<Producto>();
        facturas = new ArrayList<Factura>();
    }

    public void cargarClientes(){
        clientes.add(new Cliente("1801234567", "Juan Toapanta", "Ambato", "099123456"));
        clientes.add(new Cliente("1809876543", "María Estrella", "Ficoa", "099888888"));
    }

    public void cargarProductos(){
        productos.add(new ProductoPerecedero("1", "Manjar de Leche (Kg)", 40, 10, 4.50, "2026-06-15"));
        productos.add(new ProductoPerecedero("2", "Alfajores de Guayaba (Caja)", 5, 8, 6.00, "2026-05-20"));
        productos.add(new ProductoNoPerecedero("3", "Frascos de Vidrio c/tapa", 100, 20, 0.45));
        productos.add(new ProductoNoPerecedero("4", "Cajas de Cartón p/Dulces", 12, 15, 0.30));
    }

    public List<Cliente> getClientes() { return clientes; }
    public List<Producto> getProductos() { return productos; }
    public List<Factura> getFacturas() { return facturas; }

    public void agregarCliente(String cedula, String nombre, String direccion, String telefono){
        if(buscarCliente(cedula) == null){
            clientes.add(new Cliente(cedula, nombre, direccion, telefono));
        } else {
            System.out.println("El cliente ya se encuentra registrado.");
        }
    }

    public void agregarProductoPerecedero(String codigo, String nombre, int stock, int stockMinimo, double precio, String fechaCad){
        if(buscarProducto(codigo) == null){
            productos.add(new ProductoPerecedero(codigo, nombre, stock, stockMinimo, precio, fechaCad));
        } else {
            System.out.println("Código de producto duplicado.");
        }
    }

    public void agregarProductoNoPerecedero(String codigo, String nombre, int stock, int stockMinimo, double precio){
        if(buscarProducto(codigo) == null){
            productos.add(new ProductoNoPerecedero(codigo, nombre, stock, stockMinimo, precio));
        } else {
            System.out.println("Código de producto duplicado.");
        }
    }

    public Cliente buscarCliente(String cedula){
        for(Cliente c : clientes){
            if(c.getCedula().equals(cedula)) return c;
        }
        return null;
    }

    public Producto buscarProducto(String codigo){
        for(Producto p : productos){
            if(p.getCodigo().equals(codigo)) return p;
        }
        return null;
    }

    public String verificarAlertasGlobales() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== REPORTE DE ALERTAS AUTOMÁTICAS (Ambato) ===\n");
        for (Producto p : productos) {
            String estado = p.verificarEstado();
            if (!estado.equals("Estado: Óptimo") && !estado.equals("Estado: Stock Suficiente")) {
                sb.append("- [").append(p.getNombre()).append("]: ").append(estado).append("\n");
            }
        }
        return sb.toString();
    }

    public void agregarFactura(Factura f){ facturas.add(f); }

    public List<Factura> buscarFacturaCliente(String cedula){
        List<Factura> lista = new ArrayList<>();
        for(Factura f : facturas){
            if(f.getCliente().getCedula().equals(cedula)) lista.add(f);
        }
        return lista;
    }

    public String mostrarColeccion(ArrayList lista){
        StringBuilder sb = new StringBuilder();
        for(Object c : lista){
            sb.append(c).append("\n");
        }
        return sb.toString();
    }
}