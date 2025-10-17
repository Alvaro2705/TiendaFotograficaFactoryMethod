package factory;

import java.util.List;
import models.Foto;
import models.Impresion;
import models.Producto;

/**
 * Creador concreto que genera objetos de tipo Impresion.
 */
public class CreadorImpresion extends Creador {
    private String tipo;
    private List<Foto> fotos;
    private int idProducto;

    public CreadorImpresion(String tipo, List<Foto> fotos, int idProducto) {
        this.tipo = tipo;
        this.fotos = fotos;
        this.idProducto = idProducto;
    }

    @Override
    public Producto crearProducto() {
        return new Impresion(tipo, fotos, idProducto, idProducto);
    }
}
