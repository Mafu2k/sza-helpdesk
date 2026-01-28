package pl.aac.app.projektzal.exception;

public class TicketNotFoundException extends RuntimeException {

    public TicketNotFoundException(Long id) {
        super("Nie znaleziono zgloszenia o ID: " + id);
    }

    public TicketNotFoundException(String message) {
        super(message);
    }
}
