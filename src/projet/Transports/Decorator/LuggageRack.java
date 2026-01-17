package projet.Transports.Decorator;
import java.util.List;

import projet.Transports.Vehicle;

/**
 * vehicle decorator
 */
public class LuggageRack extends VehicleDecorator {
    /**
     * price for this decorator
     */
    private static final double PRICE = 0.50; 
    /**
     * name of the decorator 
     */
    private final String NAME= "Luggage Rack"; 

    /**
     * Add a Luggage Rack to the given vehicle
     * @param transport the vehicle to decorate
     */
    public LuggageRack(Vehicle transport){
        super(transport);
    }

    /**
     * Return the current price for the vehicle AND the decorator
     * @return the price
     */
    public double getPrice(){
        return super.getPrice()+PRICE; 
    }

    /**
     * Decorate the vehicle 
     * @return the list of decoarations
     */
    public String decorate(){
        return super.decorate() + ", " + NAME; 
    }

    /**
     * Add the decorations to the list of current decorations on the vehicle
     * @return the list of decorations
     */
    public List<String> getCurrentDecorations() {
        List<String> res= super.getDecorations();
        res.add(NAME);
        return res; 
    }
}