package com.ticketgo.repository;

import com.ticketgo.model.Ticket;
import com.ticketgo.model.Ticket.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    Optional<Ticket> findByQrHash(String qrHash);
    List<Ticket> findByOrderId(Long orderId);
    List<Ticket> findByStatus(TicketStatus status);
    List<Ticket> findByTicketTypeEventId(Long eventId);
}

