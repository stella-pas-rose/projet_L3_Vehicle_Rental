package projet.Users;

import projet.Users.Actions.CustomerAction;
import projet.ControlStations.Station;
import projet.Exceptions.VehicleNotAvailableException;
import projet.Transports.Vehicle;

/**
 * a customer
 */
public class Customer extends User{

    /**
     * the money the customer have on his account 
     */
    private double credit; 
    /**
     * the action for a customer
     */
    private CustomerAction customerAction; 
    
    /**
     * build a customer with a given id, name  and number of credit
     * @param id the id
     * @param name the name
     * @param credit the number of credit
     */
    public Customer(int id, String name, Double credit){
        super(id, name);
        this.credit= credit; 
        this.customerAction = new CustomerAction(); 
    }

    /**
     * return the customer credit on his account
     * @return the number of credit
     */
    public double getCredit(){
        return this.credit; 
    }

    /**
     * add a specific number of credit on the customer s account
     * @param credit the number of credit to add
     */
    public void addCredit(double credit){
        this.credit += credit;
    } 

    /**
     * remove a specific number of credit to the customer s account
     * @param price the number of credit to remove
     */
    public void pay(double price){
        this.credit = this.credit - price; 
    }

    /**
     * act as a customer
     * @throws VehicleNotAvailableException if the vehicle is not available
     */
    public void action(Vehicle vehicle, Station station) throws VehicleNotAvailableException{
        this.customerAction.act(this, vehicle, station);
    }
    
}
