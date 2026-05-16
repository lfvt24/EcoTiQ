package org.ecotiq.repository;

import org.ecotiq.model.Ticket;

import java.util.Optional;

public interface TicketRepository extends GenericRepository<Ticket, Integer> {
    Optional<Ticket> findByCodigoQr(String codigoQr);

    boolean existsByCodigoQr(String codigoQr);
}

