import java.util.Scanner;

/**
 * Clase principal para manejar la AppStore.
 */
public class MainAppStore
{
    // -----------------------------------------------------------------
    // Atributos
    // -----------------------------------------------------------------

    /**
     * Scanner para lectura de datos.
     */
    private static Scanner lector;

    /**
     * Los 4 juegos de la tienda.
     */
    private static Juego juego1;
    private static Juego juego2;
    private static Juego juego3;
    private static Juego juego4;

    // -----------------------------------------------------------------
    // Métodos
    // -----------------------------------------------------------------

    /**
     * Punto de entrada de la aplicación.
     */
    public static void main( String[] args )
    {
        // Inicialización de objetos (Punto 1 de la rúbrica: 1 pts)
        lector = new Scanner(System.in);

        // Creamos los juegos con datos de ejemplo (Nombre, Categoría, Precio, Tamaño, Iniciales)
        juego1 = new Juego("Tetris", Juego.Categoria.ROMPECABEZAS, 10, 500, 50);
        juego2 = new Juego("FIFA 26", Juego.Categoria.DEPORTE, 60, 45000, 30);
        juego3 = new Juego("Call of Duty", Juego.Categoria.ACCION, 70, 80000, 20);
        juego4 = new Juego("Chess Master", Juego.Categoria.ROMPECABEZAS, 15, 300, 40);

        int opcion = 0;

        // Menú y Case (Punto 2: 0.5 pts)
        while (opcion != 6)
        {
            System.out.println("\n--- MENU APPSTORE ---");
            System.out.println("1. Visualizar información de juegos");
            System.out.println("2. Comprar licencias (Abastecer stock)");
            System.out.println("3. Vender licencias");
            System.out.println("4. Consultar juego más vendido");
            System.out.println("5. Consultar descuentos por volumen");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = lector.nextInt();

            switch (opcion)
            {
                case 1:
                    visualizarInformacion();
                    break;
                case 2:
                    comprarLicenciasMain();
                    break;
                case 3:
                    venderLicenciasMain();
                    break;
                case 4:
                    consultarMasVendido();
                    break;
                case 5:
                    consultarDescuentos();
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    /**
     * Muestra la información de cada juego. (Punto 3: 0.5 pts)
     */
    private static void visualizarInformacion()
    {
        System.out.println("\n--- DETALLE DE JUEGOS ---");
        // Invocamos los métodos "dar..." de la clase Juego
        imprimirDatos(juego1);
        imprimirDatos(juego2);
        imprimirDatos(juego3);
        imprimirDatos(juego4);
    }

    /**
     * Método auxiliar para no repetir código de impresión.
     */
    private static void imprimirDatos(Juego pJuego)
    {
        System.out.println("Nombre: " + pJuego.darNombre() +
                " | Cat: " + pJuego.darCategoria() +
                " | Stock: " + pJuego.darCantidadLicencias() +
                " | Vendidas: " + pJuego.darCantidadVendidas());
    }

    /**
     * Permite comprar (abastecer) licencias. (Punto 4: 1 pts)
     */
    private static void comprarLicenciasMain()
    {
        System.out.println("¿A qué juego desea comprar licencias? (1:Tetris, 2:FIFA, 3:CoD, 4:Chess)");
        int num = lector.nextInt();
        System.out.print("Cantidad a comprar: ");
        int cant = lector.nextInt();

        if(num == 1) juego1.comprarLicencias(cant);
        else if(num == 2) juego2.comprarLicencias(cant);
        else if(num == 3) juego3.comprarLicencias(cant);
        else if(num == 4) juego4.comprarLicencias(cant);

        System.out.println("Stock actualizado correctamente.");
    }

    /**
     * Permite vender licencias a clientes. (Punto 5: 1 pts)
     */
    private static void venderLicenciasMain()
    {
        System.out.println("¿Qué juego desea vender? (1-4)");
        int num = lector.nextInt();
        System.out.print("Cantidad a vender: ");
        int cant = lector.nextInt();

        boolean exito = false;
        if(num == 1) exito = juego1.venderLicencias(cant);
        else if(num == 2) exito = juego2.venderLicencias(cant);
        else if(num == 3) exito = juego3.venderLicencias(cant);
        else if(num == 4) exito = juego4.venderLicencias(cant);

        if(exito) System.out.println("Venta realizada con éxito.");
        else System.out.println("Error: No hay suficientes licencias disponibles.");
    }

    /**
     * Compara las ventas y muestra el mayor. (Punto 6: 0.5 pts)
     */
    private static void consultarMasVendido()
    {
        Juego mayor = juego1;
        if(juego2.darCantidadVendidas() > mayor.darCantidadVendidas()) mayor = juego2;
        if(juego3.darCantidadVendidas() > mayor.darCantidadVendidas()) mayor = juego3;
        if(juego4.darCantidadVendidas() > mayor.darCantidadVendidas()) mayor = juego4;

        System.out.println("El juego más vendido es: " + mayor.darNombre() +
                " con " + mayor.darCantidadVendidas() + " ventas.");
    }

    /**
     * Calcula descuentos según el volumen. (Punto 7: 0.5 pts)
     */
    private static void consultarDescuentos()
    {
        // Aquí simulamos un pedido masivo para calcular el descuento
        System.out.println("Simulación de pedido masivo:");
        System.out.print("Cant. Tetris (Rompecabezas): "); int c1 = lector.nextInt();
        System.out.print("Cant. FIFA (Deporte): "); int c2 = lector.nextInt();
        System.out.print("Cant. CoD (Acción): "); int c3 = lector.nextInt();
        System.out.print("Cant. Chess (Rompecabezas): "); int c4 = lector.nextInt();

        int totalRompecabezas = c1 + c4;
        int totalDeporte = c2;
        int totalAccion = c3;

        double subtotal = (c1*juego1.darPrecio()) + (c2*juego2.darPrecio()) +
                (c3*juego3.darPrecio()) + (c4*juego4.darPrecio());

        double descuento = 0;

        // Regla 1: Al menos 25 rompecabezas -> 20%
        if (totalRompecabezas >= 25) {
            descuento = subtotal * 0.20;
            System.out.println("Aplica Promoción 1: 20% de descuento.");
        }
        // Regla 2: 20 deportes Y 15 acción -> 15%
        else if (totalDeporte >= 20 && totalAccion >= 15) {
            descuento = subtotal * 0.15;
            System.out.println("Aplica Promoción 2: 15% de descuento.");
        } else {
            System.out.println("No aplica ninguna promoción.");
        }

        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento: $" + descuento);
        System.out.println("Total a pagar: $" + (subtotal - descuento));
    }
}
