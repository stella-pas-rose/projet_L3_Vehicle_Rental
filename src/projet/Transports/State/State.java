package projet.Transports.State;

import projet.ControlStations.Station;
import projet.Exceptions.*;
import projet.Transports.*;


/**
 * a class to represent all kind of state for a vehicle 
 */
public abstract class State {

    /**
     * the vehicle 
     */
    protected Vehicle vehicle;
    /**
     * true of the vehicle is currently available, false otherwise
     */
    protected Boolean available;
    /**
     * true if the vehicle is currently out of service, false otherwise
     */
    protected Boolean isBroken; 
    /**
     * true if the vehicle is stealable
     */
    protected Boolean stealable; 

    /**
     * initiate a brand new vehicle 
     * @param vehicle the vehicle 
     */
    protected State(Vehicle vehicle){
        this.vehicle = vehicle;
        this.available = true;
        this.isBroken = false; 
        this.stealable = false;  
    }

    /**
     * return if the vehicle is available or not
     * @return true or false depending the current vehicle state
     */
    public Boolean isAvailable(){
        return this.available; 
    }

    /**
     * return true if the vehicle is broken or not
     * @return true or false depending on the current vehicle state 
     */
    public Boolean isBroken(){
        return this.isBroken; 
    }

    /**
     * return true id the vehicle is stealable, false otherwise 
     * @return true of false depending on the stealable value 
     */
    public Boolean isStealable(){
        return this.stealable; 
    }

    /**
     * change the boolean of stealable 
     * @param value true or false depending of what you want 
     */
    public void setStealable(Boolean value){
        this.stealable = value; 
    }

    /**
     * steal the vehicle
     * @param station the station
     * @throws VehicleNotStealableException if the vehicle can t be stolen
     * @throws TransportNotInStationException if the vehicle is not in the station
     */
    public abstract void steal(Station station) throws VehicleNotStealableException, TransportNotInStationException; 
    
    /**
     * rent a vehicle 
     * @param station the station from where you want to rent the vehicle 
     * @throws VehicleNotAvailableException if the vehicle isn't available to rent
     * @throws TransportNotInStationException if the vehicle isn't in the station
     */
    public abstract void rent(Station station) throws VehicleNotAvailableException, TransportNotInStationException;
    
    /**
     * give a vehicle back 
     * @param station the station
     * @throws IncompatibleStateVehiculeException give back a vehicle 
     * @throws VehicleNotAvailableException if the vehicle isn't available 
     * @throws AlreadyFullStationException if the station is already full 
     */
    public abstract void back(Station station) throws IncompatibleStateVehiculeException, VehicleNotAvailableException, AlreadyFullStationException;
    
    /**
     * break a Vehicle
     */
    public abstract void breakV();
    
    /**
     * repear a broken Vehicle 
     */
    public abstract void repear(); 

}

