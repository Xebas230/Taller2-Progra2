package sistemafacturacion.interfaz;

import sistemafacturacion.negocio.*;
import sistemafacturacion.util.GestionInventario;
import java.util.ArrayList;
import java.util.Scanner;

public class MainFacturacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestionInventario gi = new GestionInventario();
        gi.cargarClientes();
        gi.cargarProductos();
        int op;

        do {
            menu();
            op = Integer.parseInt(sc.nextLine());
            switch (op) {
                case 1:
                    System.out.print("Cédula: "); String ced = sc.nextLine();
                    System.out.print("Nombre: "); String nom = sc.nextLine();
                    System.out.print("Dirección: "); String dir = sc.nextLine();
                    System.out.print("Teléfono: "); String tel = sc.nextLine();
                    gi.agregarCliente(ced, nom, dir, tel);
                    break;
                case 2:
                    System.out.print("Código: "); String cod = sc.nextLine();
                    System.out.print("Nombre: "); String nProd = sc.nextLine();
                    System.out.print("Stock Inicial: "); int st = Integer.parseInt(sc.nextLine());
                    System.out.print("Stock Mínimo: "); int stMin = Integer.parseInt(sc.nextLine());
                    System.out.print("Costo/Precio: "); double pr = Double.parseDouble(sc.nextLine());
                    System.out.print("¿Es Perecedero? (1: Sí / 2: No): "); int tipo = Integer.parseInt(sc.nextLine());

                    if (tipo == 1) {
                        System.out.print("Fecha de Caducidad (YYYY-MM-DD): "); String fCad = sc.nextLine();
                        gi.agregarProductoPerecedero(cod, nProd, st, stMin, pr, fCad);
                    } else {
                        gi.agregarProductoNoPerecedero(cod, nProd, st, stMin, pr);
                    }
                    break;
                case 3:
                    System.out.println(gi.mostrarColeccion((ArrayList) gi.getClientes()));
                    break;
                case 4:
                    System.out.println(gi.mostrarColeccion((ArrayList) gi.getProductos()));
                    break;
                case 5:
                    // NUEVA OPCIÓN: Ejecuta el método polimórfico global de control de calidad[cite: 6]
                    System.out.println(gi.verificarAlertasGlobales());
                    break;
                case 6:
                    System.out.print("Ingrese la cédula del cliente: ");
                    String cedula = sc.nextLine();
                    Cliente c = gi.buscarCliente(cedula);
                    if (c != null) {
                        Factura f = new Factura(c);
                        gi.agregarFactura(f);
                        int continuar = 1;
                        while (continuar == 1) {
                            System.out.print("Ingrese código del dulce/insumo: ");
                            String codigo = sc.nextLine();
                            Producto p = gi.buscarProducto(codigo);
                            if (p != null) {
                                System.out.print("Cantidad: ");
                                int cantidad = Integer.parseInt(sc.nextLine());
                                if (p.venderInventario(cantidad) > 0) {
                                    if (p instanceof ProductoPerecedero) {
                                        f.agregarProducto(new ProductoPerecedero(p.getCodigo(), p.getNombre(), cantidad, p.getStockMinimo(), p.getPrecio(), ((ProductoPerecedero) p).getFechaCaducidad().toString()));
                                    } else {
                                        f.agregarProducto(new ProductoNoPerecedero(p.getCodigo(), p.getNombre(), cantidad, p.getStockMinimo(), p.getPrecio()));
                                    }
                                } else {
                                    System.out.println("Error: Stock insuficiente en bodega.");
                                }
                            } else {
                                System.out.println("Producto no registrado.");
                            }
                            System.out.print("¿Desea ingresar otro producto? (1: Sí / 2: Salir): ");
                            continuar = Integer.parseInt(sc.nextLine());
                        }
                        f.calcularTotal();
                        System.out.println("\n" + f);
                    } else {
                        System.out.println("Cliente no encontrado.");
                    }
                    break;
                case 7:
                    System.out.print("Cédula del cliente: ");
                    String cc = sc.nextLine();
                    System.out.println(gi.mostrarColeccion((ArrayList) gi.buscarFacturaCliente(cc)));
                    break;
            }
        } while (op != 8);
    }

    public static void menu() {
        System.out.println("\n--- Dulces Artesanales Sabores de la Sierra ---");
        System.out.println("1. Registrar Cliente");
        System.out.println("2. Registrar Insumo/Dulce (Inventario)");
        System.out.println("3. Mostrar Clientes");
        System.out.println("4. Ver Inventario Completo");
        System.out.println("5. Verificar Alertas de Caducidad y Mínimos (UML)");
        System.out.println("6. Generar Venta/Facturación");
        System.out.println("7. Historial de Facturas de un Cliente");
        System.out.println("8. Salir");
        System.out.print("Seleccione una opción: ");
    }
}