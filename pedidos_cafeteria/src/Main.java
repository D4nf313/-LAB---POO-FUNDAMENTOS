import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal para probar el sistema de pedidos de cafetería
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PEDIDOS DE CAFETERÍA ===\n");

        // 1. Crear varios productos
        System.out.println("1. CREANDO PRODUCTOS...");
        Producto cafe = new Producto("Café Americano", 2.50);
        Producto te = new Producto("Té Verde", 2.00);
        Producto capuccino = new Producto("Capuccino", 3.50);
        Producto pastel = new Producto("Pastel de Chocolate", 4.00);
        Producto sandwich = new Producto("Sandwich de Pollo", 5.00);

        // Mostrar productos creados
        System.out.println("Productos disponibles:");
        cafe.mostrarInformacion();
        System.out.println();
        te.mostrarInformacion();
        System.out.println();
        capuccino.mostrarInformacion();
        System.out.println("\n");

        // 2. Crear varios pedidos con esos productos
        System.out.println("2. CREANDO PEDIDOS...");
        Pedido pedido1 = new Pedido("P001", cafe, 2);
        Pedido pedido2 = new Pedido("P002", te, 1);
        Pedido pedido3 = new Pedido("P003", capuccino, 3);
        Pedido pedido4 = new Pedido("P004", pastel, 1);
        Pedido pedido5 = new Pedido("P005", sandwich, 2);
        Pedido pedido6 = new Pedido("P006", cafe, 1);

        // 3. Crear una cafetería
        System.out.println("\n3. CREANDO CAFETERÍA...");
        Cafeteria miCafeteria = new Cafeteria("El Rincón del Café");
        System.out.println("Cafetería creada: " + miCafeteria.getNombre());

        // 4. Agregar los pedidos a la cafetería
        System.out.println("\n4. AGREGANDO PEDIDOS A LA CAFETERÍA...");
        miCafeteria.agregarPedido(pedido1);
        miCafeteria.agregarPedido(pedido2);
        miCafeteria.agregarPedido(pedido3);
        miCafeteria.agregarPedido(pedido4);
        miCafeteria.agregarPedido(pedido5);
        miCafeteria.agregarPedido(pedido6);

        // 5. Entregar algunos pedidos
        System.out.println("\n5. ENTREGANDO PEDIDOS...");
        pedido1.marcarComoEntregado();
        pedido2.marcarComoEntregado();
        pedido3.marcarComoEntregado();
        pedido4.marcarComoEntregado();
        // Los pedidos 5 y 6 quedan pendientes

        System.out.println("\n");

        // 6. Mostrar resultados
        System.out.println("6. MOSTRANDO RESULTADOS...\n");

        // a) Los detalles de cada pedido
        miCafeteria.mostrarTodosLosPedidos();

        // b) Las ventas totales de la cafetería
        miCafeteria.mostrarVentasTotales();

        // c) Cuántas unidades se vendieron de cada producto
        miCafeteria.mostrarReporteProductos();

        // Mostrar información actualizada de productos
        System.out.println("=== ESTADO ACTUAL DE PRODUCTOS ===");
        cafe.mostrarInformacion();
        System.out.println();
        te.mostrarInformacion();
        System.out.println();
        capuccino.mostrarInformacion();
        System.out.println();
        pastel.mostrarInformacion();
        System.out.println();
        sandwich.mostrarInformacion();

        // Probar entregar un pedido pendiente
        System.out.println("\n=== ENTREGANDO PEDIDO PENDIENTE ===");
        pedido5.marcarComoEntregado();

        System.out.println("\n=== VENTAS ACTUALIZADAS ===");
        miCafeteria.mostrarVentasTotales();
        miCafeteria.mostrarReporteProductos();
    }
}