package models;

/**
 * Representa una foto que forma parte de una impresión.
 */
public class Foto {
    private String nombreArchivo;
    private String formato;
    private double tamañoMB;
    private String resolucion;

    public Foto(String nombreArchivo, String formato, double tamañoMB, String resolucion) {
        this.nombreArchivo = nombreArchivo;
        this.formato = formato;
        this.tamañoMB = tamañoMB;
        this.resolucion = resolucion;
    }

    @Override
    public String toString() {
        return nombreArchivo + " (" + formato + ", " + tamañoMB + "MB, " + resolucion + ")";
    }
}
