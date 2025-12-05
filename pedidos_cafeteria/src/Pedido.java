
public class Pedido {
    // Atributos
    private String id;
    private Producto producto;
    private int cantidad;
    private boolean entregado;


    public Pedido(String id, Producto producto, int cantidad) {
        this.id = id;
        this.producto = producto;
        this.cantidad = cantidad;
        this.entregado = false; // Inicialmente no está entregado
    }

    public void marcarComoEntregado() {
        if (!entregado) {
            this.entregado = true;
            producto.registrarVenta(cantidad);
            System.out.println("Pedido " + id + " marcado como entregado.");
        } else {
            System.out.println("El pedido " + id + " ya estaba entregado.");
        }
    }


    public double calcularTotal() {
        return producto.getPrecio() * cantidad;
    }


    public void mostrarDetalle() {
        System.out.println("=== Detalle del Pedido ===");
        System.out.println("ID: " + id);
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Precio unitario: $" + producto.getPrecio());
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total: $" +  calcularTotal());
        System.out.println("Estado: " + (entregado ? "ENTREGADO" : "PENDIENTE"));
        System.out.println("==========================");
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public boolean isEntregado() {
        return entregado;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}