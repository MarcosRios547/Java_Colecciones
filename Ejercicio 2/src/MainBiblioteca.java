public class MainBiblioteca {
    public static void main(String[] args) {

        Biblioteca b = new Biblioteca("Biblioteca Central");

        Autor a1 = new Autor("1", "Borges", "Argentina");
        Autor a2 = new Autor("2", "Gabriel Garcia Marquez", "Colombia");
        Autor a3 = new Autor("3", "Cortazar", "Argentina");

        b.agregarLibro("A10", "El Aleph", 1949, a1);
        b.agregarLibro("B20", "Rayuela", 1963, a3);
        b.agregarLibro("C30", "Ficciones", 1944, a1);
        b.agregarLibro("D40", "Cien años de soledad", 1967, a2);
        b.agregarLibro("E50", "El coronel no tiene quien le escriba", 1961, a2);

        System.out.println("\n=== LISTA DE LIBROS ===");
        b.listarLibros();

        System.out.println("\n=== BUSCAR LIBRO ===");
        b.buscarLibroPorIsbn("B20").mostrarInfo();

        System.out.println("\n=== FILTRAR POR AÑO 1967 ===");
        b.filtrarLibrosPorAnio(1967);

        System.out.println("\n=== ELIMINAR LIBRO A10 ===");
        b.eliminarLibro("A10");
        b.listarLibros();

        System.out.println("\n=== CANTIDAD TOTAL ===");
        System.out.println(b.obtenerCantidadLibros());

        System.out.println("\n=== AUTORES DISPONIBLES ===");
        b.mostrarAutoresDisponibles();
    }
}
