import java.util.ArrayList;


public class Producto {
    // Atributos
    private String nombre;
    private double precio;
    private int cantidadVendida;


    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadVendida = 0; // Inicialmente no se ha vendido nada
    }


    public void registrarVenta(int cantidad) {
        if (cantidad > 0) {
            this.cantidadVendida += cantidad;
        }
    }


    public void mostrarInformacion() {
        double totalVendido=precio * cantidadVendida;
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: $" + String.format("%.2f", precio));
        System.out.println("Cantidad vendida: " + cantidadVendida);
        System.out.println("Total vendido: $" + totalVendido);
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidadVendida() {
        return cantidadVendida;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}