package CabBooking.BackendSystem.exception;

import java.time.LocalDateTime;

public class ErrorDetails {

    private String error;
    private String details;
    private LocalDateTime timestamp;

    public ErrorDetails() {
    }

    public ErrorDetails(String error, String details, LocalDateTime timestamp) {
        this.error = error;
        this.details = details;
        this.timestamp = timestamp;
    }

}
