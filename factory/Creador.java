package factory;

import models.Producto;

/**
 * Clase abstracta que define el método de creación de productos (Factory Method).
 */
public abstract class Creador {
    public abstract Producto crearProducto();
}
