package projet.Exceptions;

/**
 * Exception on the state of the vehicle
 */
public class IncompatibleStateVehiculeException extends Exception{
    /**
     * exception without any comments
     */
    public IncompatibleStateVehiculeException(){}

    /**
     * exception with message
     * @param message the comments
     */
    public IncompatibleStateVehiculeException(String message){
        super(message); 
    }
}
