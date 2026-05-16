package org.ecotiq.servlet;

import org.ecotiq.repository.TicketRepository;
import org.ecotiq.repository.impl.TicketRepositoryImpl;
import org.ecotiq.service.TicketVentanillaService;
import org.ecotiq.service.impl.TicketVentanillaServiceImpl;

public final class ServiceFactory {

    private static final TicketRepository ticketRepo = new TicketRepositoryImpl();

    private static final TicketVentanillaService ticketVentanillaService =
            new TicketVentanillaServiceImpl(ticketRepo);

    public static TicketVentanillaService getTicketVentanilla() {
        return ticketVentanillaService;
    }

    private ServiceFactory() {
        throw new AssertionError();
    }
}

