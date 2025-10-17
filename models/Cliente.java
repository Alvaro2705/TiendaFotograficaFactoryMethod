package models;

/**
 * Representa a un cliente de la tienda fotográfica.
 */
public class Cliente {
    private String cedula;
    private String nombre;
    private String correo;

    public Cliente(String cedula, String nombre, String correo) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
    }

    public void mostrarInfo() {
        System.out.println("👤 Cliente: " + nombre + " (C.C: " + cedula + ")");
        System.out.println("📧 Correo: " + correo);
    }
}
