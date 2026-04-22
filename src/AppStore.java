/**
 * Clase que maneja la AppStore y sus políticas de compra.
 */
public class AppStore {

    // -----------------------------------------------------------------
    // 1. Constantes (0.5 pts)
    // -----------------------------------------------------------------
    public final static double PORCENTAJE = 0.25;
    public final static int LIMITE_DEPORTE_AVENTURA = 10;
    public final static int LIMITE_ACCION_VELOCIDAD = 15;

    // Atributos
    private Juego juego1;
    private Juego juego2;
    private Juego juego3;
    private Juego juego4;

    // Constructor
    public AppStore() {
        juego1 = new Juego("Tetris", Juego.Categoria.ROMPECABEZAS, 10, 500, 50);
        juego2 = new Juego("FIFA", Juego.Categoria.DEPORTE, 60, 45000, 30);
        juego3 = new Juego("CoD", Juego.Categoria.ACCION, 70, 80000, 20);
        juego4 = new Juego("Sonic", Juego.Categoria.VELOCIDAD, 20, 400, 40);
    }

    // -----------------------------------------------------------------
    // 2. darJuegoMenosVendido (1 pts)
    // -----------------------------------------------------------------
    public String darJuegoMenosVendido() {
        int v1 = juego1.darCantidadVendidas();
        int v2 = juego2.darCantidadVendidas();
        int v3 = juego3.darCantidadVendidas();
        int v4 = juego4.darCantidadVendidas();

        if (v1 == v2 && v2 == v3 && v3 == v4) return "NINGUNO";

        Juego menor = juego1;
        if (juego2.darCantidadVendidas() < menor.darCantidadVendidas()) menor = juego2;
        if (juego3.darCantidadVendidas() < menor.darCantidadVendidas()) menor = juego3;
        if (juego4.darCantidadVendidas() < menor.darCantidadVendidas()) menor = juego4;

        return menor.darNombre();
    }

    // -----------------------------------------------------------------
    // 3. darComprasPorPorentaje (1 pts)
    // -----------------------------------------------------------------
    public String darComprasPorPorentaje() {
        String menosVendidoNombre = darJuegoMenosVendido();
        if (menosVendidoNombre.equals("NINGUNO")) return "NINGUNO";

        // Buscamos cuántas licencias tiene el menos vendido
        int licenciasMenosVendido = buscarJuego(menosVendidoNombre).darCantidadLicencias();
        double limite = licenciasMenosVendido * PORCENTAJE;

        String resultado = "";
        if (juego1.darCantidadLicencias() < limite) resultado += juego1.darNombre() + " ";
        if (juego2.darCantidadLicencias() < limite) resultado += juego2.darNombre() + " ";
        if (juego3.darCantidadLicencias() < limite) resultado += juego3.darNombre() + " ";
        if (juego4.darCantidadLicencias() < limite) resultado += juego4.darNombre() + " ";

        return resultado.isEmpty() ? "NINGUNO" : resultado;
    }

    // -----------------------------------------------------------------
    // 4. Modificar metodo1 (0.5 pts)
    // -----------------------------------------------------------------
    public String metodo1() {
        return "Juegos que se deben comprar por política de porcentaje: " + darComprasPorPorentaje();
    }

    // -----------------------------------------------------------------
    // 5. seDebeComprarPorCategoria (1 pts)
    // -----------------------------------------------------------------
    public boolean seDebeComprarPorCategoria(String pNombreJuego) {
        Juego j = buscarJuego(pNombreJuego);
        if (j == null) return false;

        int cant = j.darCantidadLicencias();
        Juego.Categoria cat = j.darCategoria();

        if ((cat == Juego.Categoria.DEPORTE || cat == Juego.Categoria.AVENTURA) && cant < LIMITE_DEPORTE_AVENTURA) {
            return true;
        }
        if ((cat == Juego.Categoria.ACCION || cat == Juego.Categoria.VELOCIDAD) && cant < LIMITE_ACCION_VELOCIDAD) {
            return true;
        }
        return false;
    }

    // -----------------------------------------------------------------
    // 6. Modificar metodo2 (1 pts)
    // -----------------------------------------------------------------
    public String metodo2() {
        String resultado = "";
        if (seDebeComprarPorCategoria(juego1.darNombre())) resultado += juego1.darNombre() + " ";
        if (seDebeComprarPorCategoria(juego2.darNombre())) resultado += juego2.darNombre() + " ";
        if (seDebeComprarPorCategoria(juego3.darNombre())) resultado += juego3.darNombre() + " ";
        if (seDebeComprarPorCategoria(juego4.darNombre())) resultado += juego4.darNombre() + " ";

        return resultado.isEmpty() ? "NINGUNO" : resultado;
    }

    // Método auxiliar para buscar juego por nombre
    private Juego buscarJuego(String pNombre) {
        if (juego1.darNombre().equals(pNombre)) return juego1;
        if (juego2.darNombre().equals(pNombre)) return juego2;
        if (juego3.darNombre().equals(pNombre)) return juego3;
        if (juego4.darNombre().equals(pNombre)) return juego4;
        return null;
    }
}
