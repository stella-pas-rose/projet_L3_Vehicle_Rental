package projet.Users;
import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.IncompatibleStateVehiculeException;
import projet.Exceptions.TransportNotInStationException;
import projet.Exceptions.VehicleNotAvailableException;
import projet.Exceptions.VehicleNotStealableException;
import projet.Transports.Vehicle;

/**
 * represent all the differnet types of users
 */
public abstract class User {
    /**
     * the user id 
     */
    protected int id; 
    /**
     * the user name
     */
    protected String name; 
    /**
     * the user vehicle 
     */
    protected Vehicle vehicle; 

    /**
     * create a user with a unique id and a number of credit
     * @param id a personnal id 
     * @param name the name of the user
     */
    public User( int id, String name){
        this.id= id;
        this.name = name;
        this.vehicle= null;
    }

    /**
     * return the users's id
     * @return the id 
     */
    public int getId(){
        return this.id;
    }

    /**
     * return the user's name
     * @return the name
     */
    public String getName(){
        return this.name; 
    }

    /**
     * return the user's vehicle
     * @return the vehicle
     */
    public Vehicle getVehicle(){
        return this.vehicle; 
    }

    /**
     * change the value of vehicle
     * @param vehicle the vehicle
     */
    public void setVehicle(Vehicle vehicle){
        this.vehicle= vehicle; 
    }

    /**
     * turn a user into string
     */
    public String toString() {
        return "Name: " + this.name + ", Id: " + this.id;
    }

    /**
     * do the action set for a specific type of user
     * @param vehicle the vehicle
     * @param station the station
     * @throws VehicleNotAvailableException if the vehicle is not available
     * @throws IncompatibleStateVehiculeException if the vehicle is in the wrong state
     * @throws TransportNotInStationException if the vehicle is not in the station
     * @throws VehicleNotStealableException if the vehicle is not stealable
     * @throws AlreadyFullStationException  if the station is already full
     */
    public abstract void action(Vehicle vehicle, Station station) throws VehicleNotAvailableException, IncompatibleStateVehiculeException, VehicleNotStealableException, TransportNotInStationException, AlreadyFullStationException; 

}