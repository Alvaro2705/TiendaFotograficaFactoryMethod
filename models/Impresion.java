package models;

import java.util.List;

public class Impresion extends Producto {
    private String tipo;
    private List<Foto> fotos;

    public Impresion(String tipo, List<Foto> fotos, int idProducto, double precio) {
        super(idProducto, precio);
        this.tipo = tipo;
        this.fotos = fotos;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("🖨️ Impresión " + tipo + " - $" + getPrecio());
        System.out.println("  📸 Fotos incluidas:");
        for (Foto f : fotos) {
            System.out.println("    • " + f);
        }
    }
}
