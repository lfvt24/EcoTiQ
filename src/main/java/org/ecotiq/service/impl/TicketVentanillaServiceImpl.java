package org.ecotiq.service.impl;

import org.ecotiq.model.EstadoTicket;
import org.ecotiq.model.Ticket;
import org.ecotiq.model.TipoVentaTicket;
import org.ecotiq.repository.TicketRepository;
import org.ecotiq.service.TicketVentanillaService;
import org.ecotiq.service.dto.TicketVentaResultDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.UUID;

public class TicketVentanillaServiceImpl implements TicketVentanillaService {
    private static final int MAX_INTENTOS_QR = 5;
    private static final DateTimeFormatter QR_TIMESTAMP =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmss", Locale.ROOT);

    private final TicketRepository ticketRepository;

    public TicketVentanillaServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public TicketVentaResultDto venderTicket(String nombrePasajero, String operador, String ruta, String precio) {
        String operadorLimpio = limpiar(operador);
        String rutaLimpia = limpiar(ruta);

        if (operadorLimpio.isBlank()) {
            return TicketVentaResultDto.error("Ingrese el nombre del operador.");
        }
        if (rutaLimpia.isBlank()) {
            return TicketVentaResultDto.error("Seleccione una ruta.");
        }

        BigDecimal precioTicket = parsearPrecio(precio);
        if (precioTicket == null || precioTicket.compareTo(BigDecimal.ZERO) <= 0) {
            return TicketVentaResultDto.error("Ingrese un precio valido para el ticket.");
        }

        Ticket ticket = new Ticket();
        ticket.setNombrePasajero(limpiar(nombrePasajero));
        ticket.setOperador(operadorLimpio);
        ticket.setRuta(rutaLimpia);
        ticket.setPrecio(precioTicket);
        ticket.setTipoVenta(TipoVentaTicket.VENTANILLA);
        ticket.setEstado(EstadoTicket.DISPONIBLE);
        ticket.setFechaVenta(LocalDateTime.now());
        ticket.setCodigoQr(generarCodigoQrUnico());

        ticketRepository.save(ticket);
        return TicketVentaResultDto.exitoso(ticket);
    }

    private String generarCodigoQrUnico() {
        for (int intento = 0; intento < MAX_INTENTOS_QR; intento++) {
            String codigo = "ECOTIQ-" + LocalDateTime.now().format(QR_TIMESTAMP) + "-"
                    + UUID.randomUUID().toString().substring(0, 8).toUpperCase(Locale.ROOT);

            if (!ticketRepository.existsByCodigoQr(codigo)) {
                return codigo;
            }
        }

        throw new IllegalStateException("No fue posible generar un codigo QR unico.");
    }

    private BigDecimal parsearPrecio(String precio) {
        try {
            return new BigDecimal(limpiar(precio).replace(",", "."));
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private String limpiar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}

