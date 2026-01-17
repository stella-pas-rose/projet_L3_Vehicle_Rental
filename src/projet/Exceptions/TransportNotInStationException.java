package projet.Exceptions;

/**
 * exception about Vehicle not being in a station
 */
public class TransportNotInStationException extends Exception {
    /**
     * exception without any comments
     */
    public TransportNotInStationException() {}

    /**
     * exception with commentary 
     * @param message the comments
     */
    public TransportNotInStationException(String message) {
        super(message);
    }

    
}
