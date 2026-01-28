package pl.aac.app.projektzal.exception;

public class InvalidPriorityException extends RuntimeException {

    public InvalidPriorityException(String priority) {
        super("Nieprawidlowy priorytet: " + priority + ". Dozwolone: LOW, MEDIUM, HIGH, CRITICAL");
    }

    public InvalidPriorityException(String message, boolean custom) {
        super(message);
    }
}
