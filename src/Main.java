public class Main {//sistema biblioteca
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║  SISTEMA DE GESTIÓN DE BIBLIOTECAS  ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // Crear biblioteca
        Biblioteca biblioteca = new Biblioteca(
                "Biblioteca Central",
                "Av. Principal #123"
        );

        // Agregar libros al catálogo
        biblioteca.agregarLibro(new Libro(
                "Cien Años de Soledad",
                "Gabriel García Márquez",
                "ISBN-001"
        ));
        biblioteca.agregarLibro(new Libro(
                "El Principito",
                "Antoine de Saint-Exupéry",
                "ISBN-002"
        ));
        biblioteca.agregarLibro(new Libro(
                "1984",
                "George Orwell",
                "ISBN-003"
        ));
        biblioteca.agregarLibro(new Libro(
                "Don Quijote de la Mancha",
                "Miguel de Cervantes",
                "ISBN-004"
        ));

        // Crear usuarios
        Usuario usuario1 = new Usuario("Ana García", "U001", "ana@email.com");
        Usuario usuario2 = new Usuario("Carlos López", "U002", "carlos@email.com");

        System.out.println();

        // Listar libros disponibles
        biblioteca.listarLibrosDisponibles();

        System.out.println("\n--- Realizando préstamos ---");

        // Realizar préstamos
        Prestamo prestamo1 = biblioteca.realizarPrestamo(usuario1, "ISBN-001");
        Prestamo prestamo2 = biblioteca.realizarPrestamo(usuario2, "ISBN-003");

        // Intentar prestar un libro ya prestado
        System.out.println("\nIntentando prestar libro ya prestado:");
        biblioteca.realizarPrestamo(usuario1, "ISBN-001");

        // Listar préstamos activos
        biblioteca.listarPrestamosActivos();

        System.out.println("\n--- Devolviendo libros ---");

        // Devolver un libro
        biblioteca.devolverLibro(prestamo1);

        // Listar libros disponibles después de devolución
        biblioteca.listarLibrosDisponibles();

        // Mostrar préstamos del usuario
        System.out.println("\n=== HISTORIAL DE " + usuario1.getNombre() + " ===");
        for (Prestamo p : usuario1.getPrestamosActivos()) {
            System.out.println("• " + p);
        }

        System.out.println("\n✓ Sistema funcionando correctamente");
    }
}