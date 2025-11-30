package peajeprepago;

public class Vehiculo {

    private final String placa;
    private final String tipo;
    private final String dniPropietario;

    public Vehiculo(String placa, String tipo, String dniPropietario) {
        this.placa = placa;
        this.tipo = tipo;
        this.dniPropietario = dniPropietario;
    }

    public String getPlaca() {
        return placa;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDniPropietario() {
        return dniPropietario;
    }

    @Override
    public String toString() {
        return "Vehiculo{" + "placa='" + placa + '\'' + ", tipo='" + tipo + '\'' + '}';
    }
}
