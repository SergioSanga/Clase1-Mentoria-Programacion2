import java.util.ArrayList;
import java.util.List;

class Biblioteca {
    private String nombre;
    private String direccion;
    private List<Libro> catalogo; // Composición: los libros pertenecen a la biblioteca
    private List<Prestamo> prestamos;

    public Biblioteca(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.catalogo = new ArrayList<>();
        this.prestamos = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        catalogo.add(libro);
        System.out.println("✓ Libro agregado: " + libro.getTitulo());
    }

    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : catalogo) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public List<Libro> buscarLibrosPorTitulo(String titulo) {
        List<Libro> resultados = new ArrayList<>();
        for (Libro libro : catalogo) {
            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    public Prestamo realizarPrestamo(Usuario usuario, String isbn) {
        Libro libro = buscarLibroPorIsbn(isbn);

        if (libro == null) {
            System.out.println("✗ Libro no encontrado");
            return null;
        }

        if (!libro.estaDisponible()) {
            System.out.println("✗ Libro no disponible para préstamo");
            return null;
        }

        Prestamo prestamo = new Prestamo(libro, usuario);
        prestamos.add(prestamo);
        System.out.println("✓ Préstamo realizado exitosamente");
        System.out.println("  Fecha de devolución: " + prestamo.getFechaFin());
        return prestamo;
    }

    public void devolverLibro(Prestamo prestamo) {
        prestamo.registrarDevolucion();
        System.out.println("✓ Libro devuelto");

        if (prestamo.tieneMulta()) {
            System.out.println("⚠ Devolución con retraso. " + prestamo.getMulta());
        }
    }

    public void listarLibrosDisponibles() {
        System.out.println("\n=== LIBROS DISPONIBLES ===");
        for (Libro libro : catalogo) {
            if (libro.estaDisponible()) {
                System.out.println("• " + libro);
            }
        }
    }

    public void listarPrestamosActivos() {
        System.out.println("\n=== PRÉSTAMOS ACTIVOS ===");
        for (Prestamo prestamo : prestamos) {
            if (!prestamo.estaDevuelto()) {
                System.out.println("• " + prestamo);

                int retraso = prestamo.calcularRetraso();
                if (retraso > 0) {
                    System.out.println("  ⚠ ALERTA: Devolución atrasada por " + retraso + " días");
                }
            }
        }
    }

    public String getNombre() { return nombre; }
}