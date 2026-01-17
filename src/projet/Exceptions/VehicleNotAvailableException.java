package projet.Exceptions;

/**
 * exception about trying to do something on a unavailable vehicle
 */
public class VehicleNotAvailableException extends Exception{
    /**
     * exception without any comments
     */
    public VehicleNotAvailableException(){}

    /**
     * exception withon commentary 
     * @param message the comments
     */
    public VehicleNotAvailableException(String message){
        super (message);
    }
}