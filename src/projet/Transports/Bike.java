package projet.Transports;
import java.util.ArrayList;
import java.util.List;

/**
 * a bike
 */
public class Bike extends Vehicle {
    
    /**
     * the price without any decorator
     */
    private static final double og_price = 5;

    /**
     * Build a Bike with a given ID
     * @param id the id
     */
    public Bike(int id) {
        super(id);  
    }

    /**
     * Return the price for this vehicle
     * @return the price
     */
    public double getPrice() {
        return og_price; 
    }

    /**
     * Decorate the Bike
     * @return the decorators
     */
    public String decorate(){
        return "Bike "+ getId(); 
    }

    /**
     * return the decorations on the bike
     * @return the list of decorators
     */
    public List<String> getCurrentDecorations() {
        return new ArrayList<>(); 
    }

    /**
     * turn a bike into string
     * @return the string
     */
    public String toString() {
        return "Bike " + super.toString();
    }


}

    
