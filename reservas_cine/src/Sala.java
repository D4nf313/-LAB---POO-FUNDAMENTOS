
public class Sala {
    // Atributos
    private String identificador;
    private String tipo; // 2D, 3D, IMAX, etc.
    private int capacidadTotal;
    private int asientosOcupados;


    public Sala(String identificador, String tipo, int capacidadTotal) {
        this.identificador = identificador;
        this.tipo = tipo;
        this.capacidadTotal = capacidadTotal;
        this.asientosOcupados = 0;
    }


    public boolean ocuparAsiento() {
        if (asientosOcupados < capacidadTotal) {
            asientosOcupados++;
            return true;
        }
        return false;
    }


    public void mostrarEstado() {
        System.out.println("=== Estado de la Sala ===");
        System.out.println("Identificador: " + identificador);
        System.out.println("Tipo: " + tipo);
        System.out.println("Capacidad total: " + capacidadTotal);
        System.out.println("Asientos ocupados: " + asientosOcupados);
        System.out.println("Asientos disponibles: " + (capacidadTotal - asientosOcupados));
        System.out.println("=========================");
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCapacidadTotal() {
        return capacidadTotal;
    }

    public int getAsientosOcupados() {
        return asientosOcupados;
    }

    public int getAsientosDisponibles() {
        return capacidadTotal - asientosOcupados;
    }
}