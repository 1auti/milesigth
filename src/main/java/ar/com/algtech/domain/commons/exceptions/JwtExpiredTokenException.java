package ar.com.algtech.domain.commons.exceptions;

public class JwtExpiredTokenException extends RuntimeException {

    public JwtExpiredTokenException(String message) {
        super(message);
    }

    public JwtExpiredTokenException(String message, Throwable cause) {
        super(message, cause);
    }
}
