
class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponible;

    public Libro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponible = true;
    }

    public void prestar() {
        if (!disponible) {
            throw new IllegalStateException("El libro no está disponible");
        }
        this.disponible = false;
    }

    public void devolver() {
        this.disponible = true;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public String getIsbn() {
        return isbn;
    }

    @Override
    public String toString() {
        return String.format("'%s' por %s [%s] - %s",
                titulo, autor, isbn, disponible ? "Disponible" : "Prestado");
    }
}