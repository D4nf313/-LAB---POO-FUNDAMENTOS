/**
 * Clase que representa la acción de un cliente reservando un asiento para una película en una sala
 */
public class Reserva {
    // Atributos que incluyen objetos de otras clases
    private Pelicula pelicula;
    private Sala sala;
    private String nombreCliente;

    /**
     * Constructor para crear una reserva
     * @param pelicula Película a reservar
     * @param sala Sala donde se proyecta la película
     * @param nombreCliente Nombre del cliente que hace la reserva
     */
    public Reserva(Pelicula pelicula, Sala sala, String nombreCliente) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.nombreCliente = nombreCliente;
    }

    /**
     * Método para ejecutar la reserva completa
     * Actualiza tanto la película como la sala
     * @return true si la reserva fue exitosa, false si no hay disponibilidad
     */
    public boolean realizarReserva() {
        // Verificar si hay entradas disponibles en la película
        if (pelicula.venderEntrada()) {
            // Verificar si hay asientos disponibles en la sala
            if (sala.ocuparAsiento()) {
                System.out.println("¡Reserva exitosa!");
                mostrarReserva();
                return true;
            } else {
                // Si no hay asientos en la sala, devolvemos la entrada a la película
                pelicula.setEntradasDisponibles(pelicula.getEntradasDisponibles() + 1);
                System.out.println("Error: No hay asientos disponibles en la sala");
            }
        } else {
            System.out.println("Error: No hay entradas disponibles para esta película");
        }
        return false;
    }

    /**
     * Método para mostrar los detalles de la reserva
     */
    public void mostrarReserva() {
        System.out.println("=== Detalles de la Reserva ===");
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Película: " + pelicula.getTitulo());
        System.out.println("Género: " + pelicula.getGenero());
        System.out.println("Duración: " + pelicula.getDuracion() + " minutos");
        System.out.println("Sala: " + sala.getIdentificador());
        System.out.println("Tipo de sala: " + sala.getTipo());
        System.out.println("==============================");
    }

    // Getters (opcionales pero útiles)
    public Pelicula getPelicula() {
        return pelicula;
    }

    public Sala getSala() {
        return sala;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }
}