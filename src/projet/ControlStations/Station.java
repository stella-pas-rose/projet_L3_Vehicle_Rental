package projet.ControlStations;


import java.util.ArrayList;
import java.util.List;

import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.TransportNotInStationException;
import projet.Transports.Vehicle;

/**
 * A station 
 */
public class Station {
    
    /**
     * the station id
     */
    private int id;
    /**
     * the station capacity 
     */
    private int capacity;
    /**
     * the list of vehicle the station contain
     */
    private List<Vehicle> transports;
    /**
     * the list of broken vehicle
     */
    private List<Vehicle> brokenVehicleList; 

    /**
     * build a station with a given id and capacity 
     * @param id the id of the station
     * @param capacity the capacity of the station
     */
    public Station(int id, int capacity){
        this.id = id;
        this.capacity = capacity;
        this.transports = new ArrayList<>();
        this.brokenVehicleList= new ArrayList<>(); 
    }

    /**
     * return the list of broken vehicle
     * @return the list of broken vehicles
     */
    public List<Vehicle> getBrokenVehicles(){
        return this.brokenVehicleList; 
    }
    
    /**
     * return the id of the station
     * @return the id
     */
    public int getId(){
        return this.id; 
    }

    /**
     * return the capacity of the station
     * @return the capacity
     */
    public int getCapacity(){
        return this.capacity;
    }

    /**
     * give back the list of Transports
     * @return the list of Transports
     */
    public List<Vehicle> getTransports() {
        return this.transports; 
    }    

    /**
     * return the available capacity in the station
     * @return int for the capacity
     */
    public int getAvailableCapacity() {
        return (this.getCapacity()-this.getNbOfTransport()); 
    }

    
    /**
     * return the number of vehicle the station contain
     * @return the number of vehicle 
     */
    public int getNbOfTransport() {
        return (this.transports.size() + this.brokenVehicleList.size());
    }

    /**
     * returns True if we can add a new Transport to the Station
     * @return a boolean
     */
    public boolean canAddTransport() {
        return (this.getAvailableCapacity()>0);
    }

    /**
     * return true if the given vehicle is currently in the station, false otherwise 
     * @param trs the transport we searching for
     * @return true or false depending if the vehicle is here or not 
     */
    public boolean countainsTransport(Vehicle trs) {
        return(this.transports.contains(trs));
    }


    /**
     * Add a new Transport if possible
     * @param trs the transport we want to add
     * @throws AlreadyFullStationException if we can't add a new transport.
     */
    public void addTransport(Vehicle trs) throws AlreadyFullStationException {
        if(this.canAddTransport()) {
            this.transports.add(trs);
            this.sendMessageAdd(trs);
        } else {
            throw new AlreadyFullStationException("Station pleine");
        }
    }

    /**
     * clear the list of vehicle 
     */
    public void clearLst() {
        this.transports = new ArrayList<>();
    }

    /**
     * Auto generates a message stating that a Transport was added.
     * @param trs the vehicle 
     */
    public void sendMessageAdd(Vehicle trs) {
        notifyControlCenter("Transport Added on Station of id " + this.getId() + ". Id of the bike is " + trs.getId());
    }

    /**
     * remove a given vehicle form the station
     * @param trs the vehicle se want to take back 
     * @throws TransportNotInStationException if the vehicle isn't in the station
     */
    public void removeTransport(Vehicle trs) throws TransportNotInStationException {
        if(this.countainsTransport(trs)) {
            this.transports.remove(trs);
            this.sendMessageRemove(trs);
        } else {
            throw new TransportNotInStationException("Transport not figuring in this Station.");
        }
    }

    /**
     * add a broken vehicle to the list of broken vehicle
     * @param v the vehicle
     * @throws AlreadyFullStationException if the station is already full
     */
    public void addBrokenTransport( Vehicle v) throws AlreadyFullStationException{
        if (this.canAddTransport()){
            this.brokenVehicleList.add(v);
            notifyControlCenter("Broken Vehicle "+ v.getId()+ " returned and stored in Station " + this.getId());
        }
        else{
            throw new AlreadyFullStationException("oula"); 
        }
    }

    /**
    * Remove a broken vehicle from the broken list and return it
    * @param v the vehicle 
    * @throws TransportNotInStationException if the vehicle isn't in the broken list
    */
    public void removeBrokenTransport(Vehicle v) throws TransportNotInStationException {
        if(this.brokenVehicleList.remove(v)) {
            notifyControlCenter("Broken Transport Removed from Station " + this.getId() + ". ID: " + v.getId());
        } else {
            throw new TransportNotInStationException("Broken Transport not found in this Station's broken list");
        }
    }

    /**
     * notify that a vehicle is removed form the station
     * @param trs the vehicle we remove 
     */
    public void sendMessageRemove(Vehicle trs) {
        notifyControlCenter("Transport Removed on Station of id " + this.getId() + ". Id of the bike is " + trs.getId());
    }

    /**
     * notify the control center
     * @param message the message we want to send 
     */
    public static void notifyControlCenter(String message) {
        ObserverStation.notify(message);
    }

    /**
     * true if it's empty, false otherwise
     * @return a boolean
     */
    public Boolean isEmpty(){
        return this.getNbOfTransport()==0; 
    }

    /**
     * true if it's full, false otherwise
     * @return a boolean
     */
    public Boolean isFull(){
        return this.getAvailableCapacity()==0; 
    }
    
    /**
     * turn a station into String 
     */
    public String toString() {
        return "Station " + this.getId()+ " contains [" + this.getNbOfTransport() + "/" + this.getCapacity()+ "] Transports";
    }

}
