package projet.Transports.Decorator;
import java.util.List;

import projet.Transports.Vehicle;

/**
 * A class of decorator to decorate a vehicle 
 */
public abstract class VehicleDecorator extends Vehicle {
    /**
     * the vehicle to decorate 
     */
    protected Vehicle decTransport; 

    /**
     * constructor of a decorator for a specific vehicle
     * @param transport the vehicle to decorate
     */
    public VehicleDecorator(Vehicle transport) {
        super(transport.getId());
        this.decTransport = transport;
    }

    /**
     * return the price
     */
    public double getPrice(){
        return decTransport.getPrice(); 
    }

    /**
     * return the decorations use for the vehicle
     * @return a list of decorations
     */
    public List<String> getDecorations(){
        return decTransport.getCurrentDecorations();
    }
    
    /**
     * decorate the vehicle 
     */
    public String decorate(){
        return decTransport.decorate();
    }

}
