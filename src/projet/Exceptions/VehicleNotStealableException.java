package projet.Exceptions;

/**
 * exception about trying to steal a unstealable vehicle
 */
public class VehicleNotStealableException extends Exception{
    /**
     * exception without any comments
     */
    public VehicleNotStealableException(){}

    /**
     * exception withon commentary 
     * @param message the comments
     */
    public VehicleNotStealableException(String message){
        super (message);
    }
}
