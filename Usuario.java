package peajeprepago;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String dni;
    private String nombre;
    private double saldo;
    private List<Vehiculo> vehiculos;
    private List<Transaccion> transacciones;

    public Usuario(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
        this.saldo = 0.0;
        this.vehiculos = new ArrayList<>();
        this.transacciones = new ArrayList<>();
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSaldo() {
        return saldo;
    }

    public void recargar(double monto) {
        this.saldo += monto;
        Transaccion t = new Transaccion("RECARGA", monto, "Recarga de saldo");
        transacciones.add(t);
    }

    public boolean descontar(double monto, String detalle) {
        if (this.saldo >= monto) {
            this.saldo -= monto;
            Transaccion t = new Transaccion("PAGO_PEAJE", -monto, detalle);
            transacciones.add(t);
            return true;
        }
        return false;
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public List<Transaccion> getTransacciones() {
        return transacciones;
    }

    public boolean agregarVehiculo(Vehiculo v) {
        for (Vehiculo existente : vehiculos) {
            if (existente.getPlaca().equalsIgnoreCase(v.getPlaca())) {
                return false;
            }
        }
        vehiculos.add(v);
        return true;
    }
}
