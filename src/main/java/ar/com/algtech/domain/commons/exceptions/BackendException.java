/**
 * 
 */
package ar.com.algtech.domain.commons.exceptions;

/**
 * @author Ing. Diego G. Farias
 *
 */
@SuppressWarnings("serial")
public class BackendException extends Exception {
    public BackendException(Exception e) {
        super(e);
    }
    
    public BackendException(String message) {
        super(message);
    }

    public BackendException(String message, Throwable cause) {
        super(message, cause);
    }
}
