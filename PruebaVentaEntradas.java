
public class PruebaVentaEntradas {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" PRUEBAS DEL SISTEMA DE VENTA");
        System.out.println("======================================");

        // PRUEBA 1: STOCK INICIAL
        VentaEntradas sistema = new VentaEntradas(6);

        comprobar(
            sistema.getEntradasDisponibles() == 6,
            "Stock inicial de 6 entradas"
        );

        // PRUEBA 2: COMPRAS INICIALES
        sistema.comprarEntrada(3);
        sistema.comprarEntrada(2);
        sistema.comprarEntrada(1);

        comprobar(
            sistema.getComprasRealizadas() == 6,
            "Se realizaron 6 compras iniciales"
        );

        comprobar(
            sistema.getEntradasDisponibles() == 0,
            "El stock quedó en cero"
        );

        // PRUEBA 3: CANCELACIONES
        sistema.cancelarCompra(2);
        sistema.cancelarCompra(1);

        comprobar(
            sistema.getEntradasCanceladas() == 3,
            "Se cancelaron 3 entradas"
        );

        comprobar(
            sistema.getEntradasDisponibles() == 3,
            "El stock aumentó a 3 después de las devoluciones"
        );

        // PRUEBA 4: SEGUNDA COMPRA
        sistema.comprarEntrada(1);
        sistema.comprarEntrada(1);
        sistema.comprarEntrada(1);

        comprobar(
            sistema.getComprasRealizadas() == 9,
            "Se realizaron 9 compras en total"
        );

        // PRUEBA 5: RESULTADO FINAL
        comprobar(
            sistema.getVentasNetas() == 6,
            "Las ventas netas son 6"
        );

        comprobar(
            sistema.getEntradasDisponibles() == 0,
            "El stock final es cero"
        );

        // PRUEBA 6: NO PERMITIR DEVOLUCIONES INVÁLIDAS
        comprobar(
            !sistema.cancelarCompra(100),
            "No permite devolver más entradas de las compradas"
        );

        comprobar(
            !sistema.cancelarCompra(0),
            "No permite devolver cero entradas"
        );

        // PRUEBA 7: LÍMITE DE 4 ENTRADAS POR COMPRADOR
        VentaEntradas sistema2 = new VentaEntradas(10);

        Comprador comprador = new Comprador("Comprador de prueba", sistema2);

        comprador.comprar(3);
        comprador.devolver(2);
        comprador.comprar(1);

        comprobar(
            comprador.getEntradasAdquiridas() == 4,
            "El comprador conserva el historial de 4 entradas adquiridas"
        );

        comprador.comprar(1);

        comprobar(
            comprador.getEntradasAdquiridas() == 4,
            "El comprador no puede superar el límite de 4 entradas"
        );

        System.out.println("\n======================================");
        System.out.println(" TODAS LAS PRUEBAS FINALIZARON");
        System.out.println("======================================");
    }

    public static void comprobar(boolean condicion, String mensaje) {

        if (condicion) {
            System.out.println("[CORRECTO] " + mensaje);
        } else {
            System.out.println("[ERROR] " + mensaje);
            throw new AssertionError("Falló la prueba: " + mensaje);
        }
    }
}
