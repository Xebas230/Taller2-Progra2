package sistemafacturacion.negocio;

public class Cliente {
    private String cedula;
    private String nombre;
    private String direccion;
    private String telefono;

    public Cliente(String cedula, String nombre, String direccion, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }

    @Override
    public String toString() {
        return "Cliente: " + nombre + " | Cédula: " + cedula + " | Ciudad: " + direccion;
    }
}