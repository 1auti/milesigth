package ar.com.milesight.commons.exceptions;

public class NotContentException extends RuntimeException {

    public NotContentException(String message) {
        super(message);
    }

    public NotContentException(String message, Throwable cause) {
        super(message, cause);
    }
}
