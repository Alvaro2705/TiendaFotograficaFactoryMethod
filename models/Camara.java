package models;

public class Camara extends Producto {
    private String marca;

    public Camara(String marca, int idProducto, double precio) {
        super(idProducto, precio);
        this.marca = marca;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("📷 Cámara " + marca + " - $" + getPrecio());
    }
}
