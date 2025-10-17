package app;

import java.util.*;
import models.*;

public class Pedido {
    private Cliente cliente;
    private List<Producto> productos;
    private String metodoPago; // 💳 nuevo atributo

    public Pedido(Cliente cliente, String metodoPago) {
        this.cliente = cliente;
        this.metodoPago = metodoPago;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    public void mostrarPedido() {
        System.out.println("========================================");
        cliente.mostrarInfo();
        System.out.println("🧾 Método de pago: " + metodoPago);
        System.out.println("🛒 Productos:");
        for (Producto p : productos) {
            p.mostrarDetalles();
        }
        System.out.println("💰 Total a pagar: $" + calcularTotal());
        System.out.println("========================================\n");
    }
}
