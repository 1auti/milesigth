package ar.com.milesight.commons.exceptions;

public class JwtDecodeTokenException extends RuntimeException {

    public JwtDecodeTokenException(String message) {
        super(message);
    }

    public JwtDecodeTokenException(String message, Throwable cause) {
        super(message, cause);
    }
}
