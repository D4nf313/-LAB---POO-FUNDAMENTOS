/**
 * Clase principal para probar el sistema de gestión de reservas
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE RESERVAS DE CINE ===\n");

        // Crear películas
        Pelicula pelicula1 = new Pelicula("Inception", "Ciencia Ficción", 148, 100);
        Pelicula pelicula2 = new Pelicula("El Padrino", "Drama", 175, 50);

        // Crear salas
        Sala sala1 = new Sala("SALA-001", "IMAX", 150);
        Sala sala2 = new Sala("SALA-002", "3D", 100);

        // Mostrar información inicial
        System.out.println("Información inicial de películas:");
        pelicula1.mostrarInformacion();
        pelicula2.mostrarInformacion();

        System.out.println("\nEstado inicial de salas:");
        sala1.mostrarEstado();
        sala2.mostrarEstado();

        // Realizar reservas
        System.out.println("\n=== PROCESO DE RESERVAS ===\n");

        // Reserva 1 - Exitosa
        Reserva reserva1 = new Reserva(pelicula1, sala1, "Juan Pérez");
        boolean resultado1 = reserva1.realizarReserva();

        System.out.println();

        // Reserva 2 - Exitosa
        Reserva reserva2 = new Reserva(pelicula1, sala1, "María García");
        boolean resultado2 = reserva2.realizarReserva();

        System.out.println();

        // Reserva 3 - Para otra película y sala
        Reserva reserva3 = new Reserva(pelicula2, sala2, "Carlos López");
        boolean resultado3 = reserva3.realizarReserva();

        // Mostrar estado después de las reservas
        System.out.println("\n=== ESTADO DESPUÉS DE LAS RESERVAS ===\n");

        System.out.println("Información de películas después de reservas:");
        pelicula1.mostrarInformacion();
        pelicula2.mostrarInformacion();

        System.out.println("\nEstado de salas después de reservas:");
        sala1.mostrarEstado();
        sala2.mostrarEstado();

        // Intentar una reserva cuando no hay entradas
        System.out.println("\n=== INTENTO DE RESERVA SIN DISPONIBILIDAD ===");
        // Agotamos las entradas de la película 2
        for (int i = 0; i < 49; i++) { // Ya se vendió 1 entrada anteriormente
            pelicula2.venderEntrada();
        }

        Reserva reserva4 = new Reserva(pelicula2, sala2, "Ana Martínez");
        boolean resultado4 = reserva4.realizarReserva();


    }
}