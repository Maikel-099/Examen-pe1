public class PruebaParte2 {
    public static void main(String[] args) {
        // 1. Creamos la tienda
        AppStore miTienda = new AppStore();

        // 2. Probamos los métodos nuevos de la Parte 2
        System.out.println("--- PRUEBA PARTE 2 ---");

        // Probamos el punto 2
        String menosVendido = miTienda.darJuegoMenosVendido();
        System.out.println("El juego menos vendido es: " + menosVendido);

        // Probamos el punto 4 (metodo1)
        System.out.println(miTienda.metodo1());

        // Probamos el punto 6 (metodo2)
        System.out.println(miTienda.metodo2());
    }
}