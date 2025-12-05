
public class Pelicula {
    // Atributos
    private String titulo;
    private String genero;
    private int duracion; // en minutos
    private int entradasDisponibles;


    public Pelicula(String titulo, String genero, int duracion, int entradasDisponibles) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.entradasDisponibles = entradasDisponibles;
    }


    public boolean venderEntrada() {
        if (entradasDisponibles > 0) {
            entradasDisponibles--;
            return true;
        }
        return false;
    }

    public void mostrarInformacion() {
        System.out.println("=== Información de la Película ===");
        System.out.println("Título: " + titulo);
        System.out.println("Género: " + genero);
        System.out.println("Duración: " + duracion + " minutos");
        System.out.println("Entradas disponibles: " + entradasDisponibles);
        System.out.println("==================================");
    }

    // Getters y Setters (opcionales pero útiles)
    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public int getEntradasDisponibles() {
        return entradasDisponibles;
    }

    public void setEntradasDisponibles(int entradasDisponibles) {
        this.entradasDisponibles = entradasDisponibles;
    }
}