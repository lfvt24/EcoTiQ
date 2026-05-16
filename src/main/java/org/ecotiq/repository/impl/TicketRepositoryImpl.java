package org.ecotiq.repository.impl;

import org.hibernate.Session;
import org.ecotiq.model.Ticket;
import org.ecotiq.repository.TicketRepository;

import java.util.Optional;

public class TicketRepositoryImpl extends GenericRepositoryImpl<Ticket, Integer> implements TicketRepository {

    public TicketRepositoryImpl() {
        super(Ticket.class);
    }

    @Override
    public Optional<Ticket> findByCodigoQr(String codigoQr) {
        try (Session session = getSessionFactory().openSession()) {
            Ticket ticket = session.createQuery(
                            "FROM Ticket t WHERE t.codigoQr = :codigoQr",
                            Ticket.class
                    )
                    .setParameter("codigoQr", codigoQr)
                    .uniqueResult();

            return Optional.ofNullable(ticket);
        }
    }

    @Override
    public boolean existsByCodigoQr(String codigoQr) {
        try (Session session = getSessionFactory().openSession()) {
            Long total = session.createQuery(
                            "SELECT COUNT(t) FROM Ticket t WHERE t.codigoQr = :codigoQr",
                            Long.class
                    )
                    .setParameter("codigoQr", codigoQr)
                    .uniqueResult();

            return total != null && total > 0;
        }
    }
}

