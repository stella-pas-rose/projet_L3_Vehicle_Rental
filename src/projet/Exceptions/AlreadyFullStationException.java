package projet.Exceptions;

/**
 * The station is Already Full
 */
public class AlreadyFullStationException extends Exception {
    /**
     * exception without any comments
     */
    public AlreadyFullStationException() {}

    /**
     * exception with message
     * @param message the comments
     */
    public AlreadyFullStationException(String message) {
        super(message);
    }
}
