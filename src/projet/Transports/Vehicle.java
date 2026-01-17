package projet.Transports;
import java.util.List;

import projet.Transports.State.*;

/**
 * represent all the different types of vehicles
 */
public abstract class Vehicle {

    /**
     * the id
     */
    private final int id; 
    /**
     *  the life of a vehicle
     */
    private int pv_left; 
    /**
     * the original state of a freshly create vehicle  
     */
    private State state = new AvailableState(this); 

    /**
     * build a transport with a given id, 
     * a resistance of 100 (because it's a new one) 
     * and no decorations
     * @param id the id
     */
    public Vehicle(int id){
        this.id= id; 
        this.pv_left= 5;
    }

    /**
     * change the current state of the vehicle by the state in parameter
     * @param state the state to set
     */
    public void setState(State state){
        this.state= state; 
    }

    /**
     * return the id of the Transport
     * @return the id
     */
    public int getId(){
        return this.id; 
    }

    /**
     * return the current resistance of the Transport
     * @return the resistance
     */
    public int getPv(){
        return this.pv_left;
    }

    /**
     * return the current vehicle state
     * @return the state
     */
    public State getState(){
        return this.state; 
    }

    /**
     * return the price of the Transport
     * @return the price
     */
    public abstract double getPrice(); 

    /**
     * return the current decorations of the Transport
     * @return the decorations
     */
    public abstract List<String> getCurrentDecorations(); 

    /**
     * return true if the vehicle is curently in rent 
     * @return false if the vehicle is usable, true otherwise
     */
    public Boolean isRentable(){
        return this.state.isAvailable();
    }

    /**
     * return true if the vehicle is stealable, false otherwise
     * @return a boolean value
     */
    public Boolean isStealable(){
        return this.state.isStealable(); 
    }

    /**
     * change the boolean of stealable 
     * @param value true or false depending of what you want 
     */
    public void setStealable(Boolean value){
        this.state.setStealable(value);
    }

    /**
     * decorate the transport
     * @return the decoration
     */
    public abstract String decorate();

    /**
     * return true if the vehicle is broken, false otherwise
     * @return a boolean value
     */
    public Boolean isBroken() {
        return this.state.isBroken();
    }

    /**
     * decrease the life of the vehicle
     */
    public void decreaseHP(){
        this.pv_left --;
        if(this.pv_left<=0) {
            this.state.breakV();
        } 
    }

    /**
     * turn a vehicle into string
     * @return the string
     */
    public String toString() {
        return this.getId() + " with " + this.getPv() + " pv left";
    }
    
    /**
     * put the vehicle back to his fullLife
     */
    public void fullHP(){
        this.pv_left= 5; 
    }


}
