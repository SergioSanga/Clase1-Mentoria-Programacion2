import java.util.ArrayList;
import java.util.List;

class Usuario {
    private String nombre;
    private String id;
    private String email;
    private List<Prestamo> historialPrestamos;

    public Usuario(String nombre, String id, String email) {
        this.nombre = nombre;
        this.id = id;
        this.email = email;
        this.historialPrestamos = new ArrayList<>();
    }

    public void agregarPrestamo(Prestamo prestamo) {
        historialPrestamos.add(prestamo);
    }

    public List<Prestamo> getPrestamosActivos() {
        List<Prestamo> activos = new ArrayList<>();
        for (Prestamo p : historialPrestamos) {
            if (!p.estaDevuelto()) {
                activos.add(p);
            }
        }
        return activos;
    }

    public String getNombre() { return nombre; }
    public String getId() { return id; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return String.format("%s (ID: %s)", nombre, id);
    }
}
