package com.pulsedesk.pulsedesk.repositories;

import com.pulsedesk.pulsedesk.models.entities.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long>
{

}