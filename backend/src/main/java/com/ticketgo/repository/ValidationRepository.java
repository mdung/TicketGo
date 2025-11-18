package com.ticketgo.repository;

import com.ticketgo.model.Validation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ValidationRepository extends JpaRepository<Validation, Long> {
    List<Validation> findByTicketId(Long ticketId);
    
    @Query("SELECT v FROM Validation v WHERE v.ticket.id = :ticketId AND v.status = 'VALID' ORDER BY v.validationTime DESC")
    List<Validation> findValidValidationsByTicketId(Long ticketId);
    
    @Query("SELECT v FROM Validation v WHERE v.ticket.ticketType.event.id = :eventId")
    List<Validation> findByEventId(Long eventId);
    
    @Query("SELECT v FROM Validation v WHERE v.validationTime BETWEEN :startTime AND :endTime")
    List<Validation> findByValidationTimeBetween(LocalDateTime startTime, LocalDateTime endTime);
}

