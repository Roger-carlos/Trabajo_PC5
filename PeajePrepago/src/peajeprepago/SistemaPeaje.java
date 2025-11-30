package peajeprepago;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaPeaje {

    private final Map<String, Usuario> usuarios;
    private final List<Peaje> peajes;
    private final List<Vehiculo> vehiculos;

    public SistemaPeaje() {
        this.usuarios = new HashMap<>();
        this.peajes = new ArrayList<>();
        this.vehiculos = new ArrayList<>();
        inicializarPeajesBase();
    }

    private void inicializarPeajesBase() {
        peajes.add(new Peaje("Línea Amarilla", 7.50));
        peajes.add(new Peaje("Ramiro Prialé", 6.50));
        peajes.add(new Peaje("Panamericana Sur - km 25", 5.00));
    }

    public boolean registrarUsuario(String dni, String nombre) {
        if (usuarios.containsKey(dni)) {
            return false;
        }
        usuarios.put(dni, new Usuario(dni, nombre));
        return true;
    }

    public boolean recargarSaldo(String dni, double monto) {
        Usuario u = usuarios.get(dni);
        if (u == null || monto <= 0) {
            return false;
        }
        u.recargar(monto);
        return true;
    }

    public Usuario buscarUsuario(String dni) {
        return usuarios.get(dni);
    }

    public boolean registrarVehiculo(String dni, String placa, String tipo) {
        Usuario u = usuarios.get(dni);
        if (u == null) {
            return false;
        }
        Vehiculo v = new Vehiculo(placa, tipo, dni);
        boolean agregado = u.agregarVehiculo(v);
        if (agregado) {
            vehiculos.add(v);
        }
        return agregado;
    }

    public Vehiculo buscarVehiculoPorPlaca(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    public boolean pagarPeaje(String dni, String placa, String nombrePeaje, double costo) {
        Usuario u = usuarios.get(dni);
        if (u == null) {
            return false;
        }

        Vehiculo v = buscarVehiculoPorPlaca(placa);
        if (v == null || !v.getDniPropietario().equals(dni)) {
            return false;
        }

        String detalle = "Pago peaje '" + nombrePeaje + "' para vehículo " + placa;
        return u.descontar(costo, detalle);
    }

    public List<Peaje> getPeajes() {
        return peajes;
    }
}