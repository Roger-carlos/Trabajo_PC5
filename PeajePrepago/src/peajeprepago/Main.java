package peajeprepago;

import java.util.Scanner;

public class Main {

    private static final SistemaPeaje sistema = new SistemaPeaje();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1" -> registrarUsuario();
                case "2" -> recargarSaldo();
                case "3" -> registrarVehiculo();
                case "4" -> pagarPeaje();
                case "5" -> consultarSaldoYMovimientos();
                case "0" -> {
                    salir = true;
                    System.out.println("Saliendo del sistema de pago anticipado de peajes...");
                }
                default -> System.out.println("Opción no válida, intenta nuevamente.");
            }
            System.out.println();
        }
    }

    private static void mostrarMenu() {
        System.out.println("======================================");
        System.out.println("  SISTEMA PEAJE PREPAGO - PERÚ");
        System.out.println("======================================");
        System.out.println("1. Registrar usuario (por DNI)");
        System.out.println("2. Recargar saldo");
        System.out.println("3. Registrar vehículo");
        System.out.println("4. Pagar peaje");
        System.out.println("5. Consultar saldo y movimientos");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opción: ");
    }

    private static void registrarUsuario() {
        System.out.print("Ingresa DNI: ");
        String dni = scanner.nextLine().trim();
        System.out.print("Ingresa nombre completo: ");
        String nombre = scanner.nextLine().trim();

        boolean creado = sistema.registrarUsuario(dni, nombre);
        if (creado) {
            System.out.println("Usuario registrado correctamente.");
        } else {
            System.out.println("Ya existe un usuario con ese DNI.");
        }
    }

    private static void recargarSaldo() {
        System.out.print("Ingresa DNI: ");
        String dni = scanner.nextLine().trim();
        System.out.print("Monto a recargar: ");
        try {
            double monto = Double.parseDouble(scanner.nextLine());
            boolean ok = sistema.recargarSaldo(dni, monto);
            if (ok) {
                System.out.println("Recarga realizada correctamente.");
            } else {
                System.out.println("No se encontró usuario con ese DNI o el monto es inválido.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Monto inválido.");
        }
    }

    private static void registrarVehiculo() {
        System.out.print("Ingresa DNI del propietario: ");
        String dni = scanner.nextLine().trim();

        if (sistema.buscarUsuario(dni) == null) {
            System.out.println("No existe un usuario con ese DNI. Primero registra al usuario.");
            return;
        }

        System.out.print("Placa del vehículo: ");
        String placa = scanner.nextLine().trim();
        System.out.print("Tipo de vehículo (auto/camión/bus, etc.): ");
        String tipo = scanner.nextLine().trim();

        boolean ok = sistema.registrarVehiculo(dni, placa, tipo);
        if (ok) {
            System.out.println("Vehículo registrado correctamente.");
        } else {
            System.out.println("Ya existe un vehículo con esa placa asociado a este usuario.");
        }
    }

    private static void pagarPeaje() {
        System.out.print("Ingresa DNI del conductor: ");
        String dni = scanner.nextLine().trim();

        Usuario usuario = (Usuario) sistema.buscarUsuario(dni);
        if (usuario == null) {
            System.out.println("No se encontró usuario con ese DNI.");
            return;
        }

        System.out.print("Placa del vehículo: ");
        String placa = scanner.nextLine().trim();

        Vehiculo vehiculo = sistema.buscarVehiculoPorPlaca(placa);
        if (vehiculo == null) {
            System.out.println("No se encontró vehículo con esa placa.");
            return;
        }

        System.out.print("Nombre del peaje: ");
        String nombrePeaje = scanner.nextLine().trim();

        System.out.print("Costo del peaje: ");
        try {
            double costo = Double.parseDouble(scanner.nextLine());
            boolean ok = sistema.pagarPeaje(dni, placa, nombrePeaje, costo);
            if (ok) {
                System.out.println("Pago realizado. ¡Buen viaje!");
            } else {
                System.out.println("Saldo insuficiente para realizar el pago.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Monto inválido.");
        }
    }

    private static void consultarSaldoYMovimientos() {
        System.out.print("Ingresa DNI: ");
        String dni = scanner.nextLine().trim();

        Usuario usuario = (Usuario) sistema.buscarUsuario(dni);
        if (usuario == null) {
            System.out.println("No se encontró usuario con ese DNI.");
            return;
        }

        System.out.println("Usuario: " + usuario.getNombre() + " - DNI: " + usuario.getDni());
        System.out.println("Saldo actual: S/ " + usuario.getSaldo());
        System.out.println("Movimientos:");
        if (usuario.getTransacciones().isEmpty()) {
            System.out.println("No hay movimientos registrados.");
        } else {
            for (Transaccion t : usuario.getTransacciones()) {
                System.out.println(t);
            }
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Liztre
 */

