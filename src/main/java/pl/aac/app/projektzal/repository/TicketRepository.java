package pl.aac.app.projektzal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pl.aac.app.projektzal.model.Priority;
import pl.aac.app.projektzal.model.Status;
import pl.aac.app.projektzal.model.Ticket;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByStatus(Status status);

    List<Ticket> findByPriority(Priority priority);

    @Query("SELECT t FROM Ticket t WHERE t.priority = :priority ORDER BY t.createdAt DESC")
    List<Ticket> findByPriorityOrderByDate(@Param("priority") Priority priority);

    List<Ticket> findByTitleContainingIgnoreCase(String title);
}
