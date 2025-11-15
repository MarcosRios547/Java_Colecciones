public class Prueba {
    public static void main(String[] args) {

        Inventario inv = new Inventario();

        Producto p1 = new Producto("A1", "Leche", 1200, 30, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("B1", "Laptop", 250000, 5, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("C1", "Remera", 4500, 20, CategoriaProducto.ROPA);
        Producto p4 = new Producto("D1", "Silla", 9000, 10, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("A2", "Galletitas", 800, 50, CategoriaProducto.ALIMENTOS);

        inv.agregarProducto(p1);
        inv.agregarProducto(p2);
        inv.agregarProducto(p3);
        inv.agregarProducto(p4);
        inv.agregarProducto(p5);

        System.out.println("\n=== LISTA DE PRODUCTOS ===");
        inv.listarProductos();

        System.out.println("\n=== BUSCAR POR ID ===");
        inv.buscarProductoPorId("B1").mostrarInfo();

        System.out.println("\n=== FILTRAR POR CATEGORiA ALIMENTOS ===");
        inv.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);

        System.out.println("\n=== ELIMINAR PRODUCTO C1 ===");
        inv.eliminarProducto("C1");
        inv.listarProductos();

        System.out.println("\n=== ACTUALIZAR STOCK A A1 ===");
        inv.actualizarStock("A1", 99);

        System.out.println("\n=== TOTAL DE STOCK ===");
        System.out.println(inv.obtenerTotalStock());

        System.out.println("\n=== PRODUCTO CON MAYOR STOCK ===");
        inv.obtenerProductoConMayorStock().mostrarInfo();

        System.out.println("\n=== PRODUCTOS ENTRE 1000 Y 3000 ===");
        inv.filtrarProductosPorPrecio(1000, 3000);

        System.out.println("\n=== CATEGORiAS DISPONIBLES ===");
        inv.mostrarCategoriasDisponibles();
    }
}
