class Multa {
    private double monto;
    private boolean pagada;
    private static final double TARIFA_DIARIA = 2.0; // Bs por día

    public Multa(int diasRetraso) {
        this.monto = diasRetraso * TARIFA_DIARIA;
        this.pagada = false;
    }

    public void pagar() {
        this.pagada = true;
    }

    public boolean estaPagada() { return pagada; }
    public double getMonto() { return monto; }

    @Override
    public String toString() {
        return String.format("Multa: Bs %.2f - %s",
                monto, pagada ? "Pagada" : "Pendiente");
    }
}