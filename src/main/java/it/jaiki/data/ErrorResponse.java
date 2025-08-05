package it.jaiki.data;

import java.time.Instant;

// Un DTO standard per le risposte di errore.
public class ErrorResponse {
    public final String message;
    public final Instant timestamp;

    private ErrorResponse(String message) {
        this.message = message;
        this.timestamp = Instant.now();
    }

    public static ErrorResponse of(String message) {
        return new ErrorResponse(message);
    }
}
