package models;

/**
 * Clase abstracta base para todos los productos de la tienda.
 */
public abstract class Producto {
    private int idProducto;
    private double precio; // 💲 Nuevo atributo

    public Producto(int idProducto, double precio) {
        this.idProducto = idProducto;
        this.precio = precio;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public double getPrecio() {
        return precio;
    }

    public abstract void mostrarDetalles();
}
