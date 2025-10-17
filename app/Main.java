package app;

import factory.*;
import models.*;
import java.util.*;

/**
 * Clase principal que ejecuta el patrón Factory Method
 * aplicado a una tienda fotográfica.
 * Permite crear diferentes tipos de productos (Cámaras e Impresiones)
 * y gestionar pedidos de varios clientes con diferentes métodos de pago.
 */
public class Main {
    public static void main(String[] args) {

        // === 📸 CLIENTES ===
        Cliente cliente1 = new Cliente("1001", "Álvaro Farrufia", "alvaro@email.com");
        Cliente cliente2 = new Cliente("1002", "María López", "maria@email.com");
        Cliente cliente3 = new Cliente("1003", "Carlos Gómez", "carlos@email.com");
        Cliente cliente4 = new Cliente("1004", "Laura Rojas", "laura@email.com");

        // === 🖼️ FOTOS ===
        List<Foto> fotos1 = Arrays.asList(
            new Foto("foto1.jpg", "JPG", 2.5, "1920x1080"),
            new Foto("foto2.jpg", "JPG", 3.1, "2560x1440")
        );

        List<Foto> fotos2 = Arrays.asList(
            new Foto("fotoA.png", "PNG", 4.0, "3840x2160"),
            new Foto("fotoB.png", "PNG", 2.8, "1920x1080")
        );

        // === 🏭 CREADORES (FACTORÍAS) ===
        Creador creadorCamaraCanon = new CreadorCamara("Canon", 1);
        Creador creadorCamaraNikon = new CreadorCamara("Nikon", 2);
        Creador creadorCamaraSony = new CreadorCamara("Sony", 3);

        Creador creadorImpresionColor = new CreadorImpresion("Color", fotos1, 4);
        Creador creadorImpresionBN = new CreadorImpresion("Blanco y Negro", fotos2, 5);

        // === 🧾 PEDIDOS ===
        Pedido pedido1 = new Pedido(cliente1, "Tarjeta de crédito");
        pedido1.agregarProducto(creadorCamaraCanon.crearProducto());
        pedido1.agregarProducto(creadorImpresionColor.crearProducto());

        Pedido pedido2 = new Pedido(cliente2, "Efectivo");
        pedido2.agregarProducto(creadorCamaraNikon.crearProducto());

        Pedido pedido3 = new Pedido(cliente3, "Transferencia bancaria");
        pedido3.agregarProducto(creadorImpresionBN.crearProducto());
        pedido3.agregarProducto(creadorCamaraSony.crearProducto());

        Pedido pedido4 = new Pedido(cliente4, "Nequi");
        pedido4.agregarProducto(creadorCamaraCanon.crearProducto());
        pedido4.agregarProducto(creadorCamaraNikon.crearProducto());
        pedido4.agregarProducto(creadorImpresionColor.crearProducto());

        // === 📦 MOSTRAR TODOS LOS PEDIDOS ===
        System.out.println("\n=== 📸 TIENDA FOTOGRÁFICA - FACTORY METHOD ===\n");

        pedido1.mostrarPedido();
        pedido2.mostrarPedido();
        pedido3.mostrarPedido();
        pedido4.mostrarPedido();

        System.out.println("✅ Fin de la simulación de pedidos.\n");
    }
}
