package peajeprepago;

public class Peaje {

    private final String nombre;
    private final double tarifaBase;

    public Peaje(String nombre, double tarifaBase) {
        this.nombre = nombre;
        this.tarifaBase = tarifaBase;
    }

    public String getNombre() {
        return nombre;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    @Override
    public String toString() {
        return nombre + " (S/ " + tarifaBase + ")";
    }
}
