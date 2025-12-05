import java.util.ArrayList;
import java.util.List;


public class Cafeteria {
    // Atributos
    private String nombre;
    private List<Pedido> pedidos;


    public Cafeteria(String nombre) {
        this.nombre = nombre;
        this.pedidos = new ArrayList<>();
    }


    public void agregarPedido(Pedido pedido) {
        pedidos.add(pedido);
        System.out.println("Pedido " + pedido.getId() + " agregado a la cafetería " + nombre);
    }


    public void mostrarTodosLosPedidos() {
        System.out.println("\n=== TODOS LOS PEDIDOS DE " + nombre.toUpperCase() + " ===");
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
        } else {
            for (Pedido pedido : pedidos) {
                pedido.mostrarDetalle();
            }
        }
        System.out.println("===========================================\n");
    }


    public void mostrarVentasTotales() {
        double totalVentas = 0.0;
        int pedidosEntregados = 0;

        for (Pedido pedido : pedidos) {
            if (pedido.isEntregado()) {
                totalVentas += pedido.calcularTotal();
                pedidosEntregados++;
            }
        }

        System.out.println("\n=== VENTAS TOTALES DE " + nombre.toUpperCase() + " ===");
        System.out.println("Pedidos entregados: " + pedidosEntregados);
        System.out.println("Total de ventas: $" +" " + totalVentas);
        System.out.println("=====================================\n");
    }


    public void mostrarReporteProductos() {
        System.out.println("\n=== REPORTE DE PRODUCTOS VENDIDOS ===");

        // Crear una lista única de productos para el reporte
        List<Producto> productosUnicos = new ArrayList<>();
        List<Integer> cantidadesTotales = new ArrayList<>();

        for (Pedido pedido : pedidos) {
            if (pedido.isEntregado()) {
                Producto producto = pedido.getProducto();

                // Buscar si el producto ya está en la lista
                int index = -1;
                for (int i = 0; i < productosUnicos.size(); i++) {
                    if (productosUnicos.get(i).getNombre().equals(producto.getNombre())) {
                        index = i;
                        break;
                    }
                }

                if (index == -1) {
                    // Producto no encontrado, agregarlo
                    productosUnicos.add(producto);
                    cantidadesTotales.add(pedido.getCantidad());
                } else {
                    // Producto encontrado, sumar la cantidad
                    cantidadesTotales.set(index, cantidadesTotales.get(index) + pedido.getCantidad());
                }
            }
        }

        // Mostrar el reporte
        if (productosUnicos.isEmpty()) {
            System.out.println("No hay productos vendidos aún.");
        } else {
            for (int i = 0; i < productosUnicos.size(); i++) {
                Producto producto = productosUnicos.get(i);
                int cantidadTotal = cantidadesTotales.get(i);
                double totalProducto = producto.getPrecio() * cantidadTotal;

                System.out.println("Producto: " + producto.getNombre());
                System.out.println("  Cantidad vendida: " + cantidadTotal);
                System.out.println("  Total: $" + String.format("%.2f", totalProducto));
                System.out.println();
            }
        }
        System.out.println("======================================\n");
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}