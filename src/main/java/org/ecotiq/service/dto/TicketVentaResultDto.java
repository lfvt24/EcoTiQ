package org.ecotiq.service.dto;

import org.ecotiq.model.Ticket;

public class TicketVentaResultDto {
    private final boolean exitoso;
    private final String mensaje;
    private final Ticket ticket;

    private TicketVentaResultDto(boolean exitoso, String mensaje, Ticket ticket) {
        this.exitoso = exitoso;
        this.mensaje = mensaje;
        this.ticket = ticket;
    }

    public static TicketVentaResultDto exitoso(Ticket ticket) {
        return new TicketVentaResultDto(true, "Venta registrada correctamente.", ticket);
    }

    public static TicketVentaResultDto error(String mensaje) {
        return new TicketVentaResultDto(false, mensaje, null);
    }

    public boolean isExitoso() {
        return exitoso;
    }

    public String getMensaje() {
        return mensaje;
    }

    public Ticket getTicket() {
        return ticket;
    }
}

