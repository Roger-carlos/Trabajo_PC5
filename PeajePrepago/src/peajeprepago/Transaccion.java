package peajeprepago;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaccion {

    private final String tipo;
    private final double monto;
    private final String detalle;
    private final LocalDateTime fechaHora;

    public Transaccion(String tipo, double monto, String detalle) {
        this.tipo = tipo;
        this.monto = monto;
        this.detalle = detalle;
        this.fechaHora = LocalDateTime.now();
    }

    public String getTipo() {
        return tipo;
    }

    public double getMonto() {
        return monto;
    }

    public String getDetalle() {
        return detalle;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return "[" + fechaHora.format(fmt) + "] " + tipo + " " + monto + " (" + detalle + ")";
    }
}
