
public class Main {

    // Ejecutar los tres compradores concurrentemente
    public static void ejecutarFase(Comprador c1,
                                    Comprador c2,
                                    Comprador c3) {

        Thread hilo1 = new Thread(c1);
        Thread hilo2 = new Thread(c2);
        Thread hilo3 = new Thread(c3);

        hilo1.start();
        hilo2.start();
        hilo3.start();

        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("La simulación fue interrumpida.");
        }
    }

    // Mostrar resultados de cada fase
    public static void mostrarResultados(String fase, VentaEntradas sistema) {

        System.out.println("\n===== RESULTADOS " + fase + " =====");

        System.out.println("Compras realizadas: "
                + sistema.getComprasRealizadas());

        System.out.println("Entradas canceladas: "
                + sistema.getEntradasCanceladas());

        System.out.println("Ventas netas: "
                + sistema.getVentasNetas());

        System.out.println("Entradas disponibles: "
                + sistema.getEntradasDisponibles());
    }

    public static void main(String[] args) {

        // STOCK INICIAL
        VentaEntradas sistema = new VentaEntradas(6);

        // Crear únicamente tres compradores
        Comprador c1 = new Comprador("Comprador 1", sistema);
        Comprador c2 = new Comprador("Comprador 2", sistema);
        Comprador c3 = new Comprador("Comprador 3", sistema);

        // CANTIDADES CONFIGURADAS ANTES DE LA SIMULACIÓN

        // FASE 1: COMPRAS INICIALES
        int compra1 = 3;
        int compra2 = 2;
        int compra3 = 1;

        // FASE 2: CANCELACIONES
        int devolucion1 = 2;
        int devolucion2 = 1;
        int devolucion3 = 0;

        // FASE 3: SEGUNDA COMPRA
        int segundaCompra1 = 1;
        int segundaCompra2 = 1;
        int segundaCompra3 = 1;

        System.out.println("SISTEMA CONCURRENTE DE VENTA DE ENTRADAS");
        System.out.println("Stock inicial: "
                + sistema.getEntradasDisponibles());

        // ==================================
        // FASE 1: COMPRAS INICIALES
        // ==================================

        System.out.println("\n========== FASE 1: COMPRAS INICIALES ==========");

        c1.programarCompra(compra1);
        c2.programarCompra(compra2);
        c3.programarCompra(compra3);

        ejecutarFase(c1, c2, c3);

        mostrarResultados("FASE 1", sistema);

        // ==================================
        // FASE 2: CANCELACIONES
        // ==================================

        System.out.println("\n========== FASE 2: CANCELACIONES ==========");

        c1.programarDevolucion(devolucion1);
        c2.programarDevolucion(devolucion2);
        c3.programarDevolucion(devolucion3);

        ejecutarFase(c1, c2, c3);

        mostrarResultados("FASE 2", sistema);

        // ==================================
        // FASE 3: SEGUNDA COMPRA
        // ==================================

        System.out.println("\n========== FASE 3: SEGUNDA COMPRA ==========");

        c1.programarCompra(segundaCompra1);
        c2.programarCompra(segundaCompra2);
        c3.programarCompra(segundaCompra3);

        ejecutarFase(c1, c2, c3);

        mostrarResultados("FASE 3", sistema);

        // ==================================
        // RESULTADO FINAL
        // ==================================

        System.out.println("\n========== RESULTADO FINAL ==========");

        System.out.println("Compras realizadas: "
                + sistema.getComprasRealizadas());

        System.out.println("Entradas canceladas: "
                + sistema.getEntradasCanceladas());

        System.out.println("Entradas vendidas netas: "
                + sistema.getVentasNetas());

        System.out.println("Entradas disponibles: "
                + sistema.getEntradasDisponibles());

        System.out.println("\nLIMITE DE COMPRAS POR COMPRADOR:");

        System.out.println(c1.getNombre() + ": "
                + c1.getEntradasAdquiridas() + " entradas adquiridas.");

        System.out.println(c2.getNombre() + ": "
                + c2.getEntradasAdquiridas() + " entradas adquiridas.");

        System.out.println(c3.getNombre() + ": "
                + c3.getEntradasAdquiridas() + " entradas adquiridas.");
    }
}
