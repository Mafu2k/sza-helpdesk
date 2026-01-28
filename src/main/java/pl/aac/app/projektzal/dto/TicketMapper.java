package pl.aac.app.projektzal.dto;

import org.springframework.stereotype.Component;
import pl.aac.app.projektzal.model.Priority;
import pl.aac.app.projektzal.model.Status;
import pl.aac.app.projektzal.model.Ticket;

@Component
public class TicketMapper {

    public TicketResponseDto toResponseDto(Ticket ticket) {
        TicketResponseDto dto = new TicketResponseDto();
        dto.setId(ticket.getId());
        dto.setTitle(ticket.getTitle());
        dto.setDescription(ticket.getDescription());
        dto.setPriority(ticket.getPriority().name());
        dto.setStatus(ticket.getStatus().name());
        dto.setCreatedAt(ticket.getCreatedAt());
        return dto;
    }

    public Ticket toEntity(TicketRequestDto dto) {
        Ticket ticket = new Ticket();
        ticket.setTitle(dto.getTitle());
        ticket.setDescription(dto.getDescription());

        Priority priority = Priority.valueOf(dto.getPriority().toUpperCase());
        ticket.setPriority(priority);

        ticket.setStatus(Status.NEW);
        ticket.setCreatedAt(java.time.LocalDateTime.now());

        return ticket;
    }

    public void updateEntity(Ticket ticket, TicketRequestDto dto) {
        ticket.setTitle(dto.getTitle());
        ticket.setDescription(dto.getDescription());

        Priority priority = Priority.valueOf(dto.getPriority().toUpperCase());
        ticket.setPriority(priority);
    }
}
