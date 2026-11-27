
public class Comprador implements Runnable {

    private String nombre;
    private VentaEntradas sistema;

    private int entradasAdquiridas;
    private int entradasConservadas;

    private int cantidad;
    private String operacion;

    public Comprador(String nombre, VentaEntradas sistema) {
        this.nombre = nombre;
        this.sistema = sistema;

        this.entradasAdquiridas = 0;
        this.entradasConservadas = 0;
    }

    // Programar una compra
    public void programarCompra(int cantidad) {
        this.cantidad = cantidad;
        this.operacion = "COMPRAR";
    }

    // Programar una devolución
    public void programarDevolucion(int cantidad) {
        this.cantidad = cantidad;
        this.operacion = "DEVOLVER";
    }

    @Override
    public void run() {

        if (operacion.equals("COMPRAR")) {
            comprar(cantidad);
        } else if (operacion.equals("DEVOLVER")) {
            devolver(cantidad);
        }
    }

    // Compra con límite máximo de 4 entradas adquiridas
    public synchronized void comprar(int cantidad) {

        if (cantidad <= 0) {
            System.out.println(nombre + ": cantidad de compra inválida.");
            return;
        }

        if (entradasAdquiridas + cantidad > 4) {
            System.out.println(nombre + ": supera el límite de 4 entradas.");
            return;
        }

        if (sistema.comprarEntrada(cantidad)) {

            entradasAdquiridas += cantidad;
            entradasConservadas += cantidad;

            System.out.println(nombre + " compró " + cantidad + " entrada(s).");

        } else {
            System.out.println(nombre + ": no hay suficientes entradas disponibles.");
        }
    }

    // Devolución de entradas
    public synchronized void devolver(int cantidad) {

        if (cantidad <= 0 || cantidad > entradasConservadas) {
            System.out.println(nombre + ": no puede devolver esa cantidad.");
            return;
        }

        if (sistema.cancelarCompra(cantidad)) {

            entradasConservadas -= cantidad;

            System.out.println(nombre + " devolvió " + cantidad + " entrada(s).");

        } else {
            System.out.println(nombre + ": no se pudo realizar la devolución.");
        }
    }

    public synchronized int getEntradasAdquiridas() {
        return entradasAdquiridas;
    }

    public synchronized int getEntradasConservadas() {
        return entradasConservadas;
    }

    public String getNombre() {
        return nombre;
    }
}
