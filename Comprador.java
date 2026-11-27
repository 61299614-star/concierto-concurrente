// Cada comprador se ejecutará como un hilo.
public class Comprador extends Thread {

    private String nombre;
    private VentaEntradas venta;
    private int comprasExitosas;

    public Comprador(String nombre, VentaEntradas venta) {
        super();
        this.nombre = nombre;
        this.venta = venta;
        this.comprasExitosas = 0;
    }

    // Método ejecutado cuando llamamos a start().
    @Override
    public void run() {
        while (venta.comprarEntrada()) {
            comprasExitosas++;

            System.out.println(nombre + " compró una entrada");

            try {
                // Pausa breve para visualizar la concurrencia.
                Thread.sleep(100);
            } catch (InterruptedException e) {
                // Restauramos el estado de interrupción.
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println(
            nombre + " finalizó. Compras realizadas: " + comprasExitosas
        );
    }

    public int getComprasExitosas() {
        return comprasExitosas;
    }
}
