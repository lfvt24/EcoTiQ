package org.ecotiq.service;

import org.ecotiq.service.dto.TicketVentaResultDto;

public interface TicketVentanillaService {
    TicketVentaResultDto venderTicket(String nombrePasajero, String operador, String ruta, String precio);
}

