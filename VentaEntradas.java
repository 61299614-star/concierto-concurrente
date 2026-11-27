
public class VentaEntradas {

    private int entradasDisponibles;
    private int comprasRealizadas;
    private int entradasCanceladas;

    public VentaEntradas(int entradasDisponibles) {
        if (entradasDisponibles < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }

        this.entradasDisponibles = entradasDisponibles;
        this.comprasRealizadas = 0;
        this.entradasCanceladas = 0;
    }

    // Compra protegida con synchronized
    public synchronized boolean comprarEntrada(int cantidad) {

        if (cantidad <= 0 || cantidad > entradasDisponibles) {
            return false;
        }

        entradasDisponibles -= cantidad;
        comprasRealizadas += cantidad;

        return true;
    }

    // Cancelación protegida con synchronized
    public synchronized boolean cancelarCompra(int cantidad) {

        if (cantidad <= 0 || cantidad > comprasRealizadas - entradasCanceladas) {
            return false;
        }

        entradasDisponibles += cantidad;
        entradasCanceladas += cantidad;

        return true;
    }

    public synchronized int getEntradasDisponibles() {
        return entradasDisponibles;
    }

    public synchronized int getComprasRealizadas() {
        return comprasRealizadas;
    }

    public synchronized int getEntradasCanceladas() {
        return entradasCanceladas;
    }

    public synchronized int getVentasNetas() {
        return comprasRealizadas - entradasCanceladas;
    }
}
