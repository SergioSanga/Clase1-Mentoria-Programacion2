import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private LocalDate fechaDevolucion;
    private boolean devuelto;
    private Multa multa;
    private static final int DIAS_PRESTAMO = 14; // 2 semanas

    public Prestamo(Libro libro, Usuario usuario) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaInicio = LocalDate.now();
        this.fechaFin = fechaInicio.plusDays(DIAS_PRESTAMO);
        this.devuelto = false;
        this.multa = null;

        libro.prestar();
        usuario.agregarPrestamo(this);
    }

    public void registrarDevolucion() {
        this.fechaDevolucion = LocalDate.now();
        this.devuelto = true;
        libro.devolver();

        // Calcular retraso y generar multa si es necesario
        int diasRetraso = calcularRetraso();
        if (diasRetraso > 0) {
            this.multa = new Multa(diasRetraso);
        }
    }

    public int calcularRetraso() {
        LocalDate fechaComparacion = devuelto ? fechaDevolucion : LocalDate.now();

        if (fechaComparacion.isAfter(fechaFin)) {
            return (int) ChronoUnit.DAYS.between(fechaFin, fechaComparacion);
        }
        return 0;
    }

    public boolean tieneMulta() {
        return multa != null;
    }

    public Multa getMulta() { return multa; }
    public boolean estaDevuelto() { return devuelto; }
    public Libro getLibro() { return libro; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getFechaFin() { return fechaFin; }

    @Override
    public String toString() {
        String estado = devuelto ? "Devuelto" : "Activo";
        String retraso = calcularRetraso() > 0 ?
                String.format(" (Retraso: %d días)", calcularRetraso()) : "";

        return String.format("Préstamo: %s - %s - Vence: %s %s%s",
                libro.getTitulo(), usuario.getNombre(), fechaFin, estado, retraso);
    }
}