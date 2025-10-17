package factory;

import models.Camara;
import models.Producto;

/**
 * Creador concreto que genera objetos de tipo Camara.
 */
public class CreadorCamara extends Creador {
    private String marca;
    private int idProducto;

    public CreadorCamara(String marca, int idProducto) {
        this.marca = marca;
        this.idProducto = idProducto;
    }

    @Override
    public Producto crearProducto() {
        return new Camara(marca, idProducto, idProducto);
    }
}
