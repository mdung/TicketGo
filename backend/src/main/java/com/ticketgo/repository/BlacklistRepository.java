package com.ticketgo.repository;

import com.ticketgo.model.Blacklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BlacklistRepository extends JpaRepository<Blacklist, Long> {
    Optional<Blacklist> findByTicketId(Long ticketId);
    boolean existsByTicketId(Long ticketId);
}

