package projet.Users.Actions;
import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.IncompatibleStateVehiculeException;
import projet.Exceptions.TransportNotInStationException;
import projet.Exceptions.VehicleNotAvailableException;
import projet.Exceptions.VehicleNotStealableException;
import projet.Transports.*;
import projet.Users.User;

/**
 * A interface to represent the different actions for each users
 * @param <T> the type of user to act
 */
public interface Actions <T extends User>{
    
    /**
     * do the action for a specific type of user
     * @param user the person who act 
     * @param v the vehicle of the action
     * @param station the station where we found the vehicle 
     * @throws VehicleNotAvailableException if the vehicles isn't available 
     * @throws IncompatibleStateVehiculeException case of wrong state
     * @throws TransportNotInStationException if you want to take a vehicle who's not in the station
     * @throws VehicleNotStealableException if the vehicle is not stealable
     * @throws AlreadyFullStationException if the station is already full
     */
    public void act(T user , Vehicle v, Station station) throws VehicleNotAvailableException, IncompatibleStateVehiculeException, TransportNotInStationException, VehicleNotStealableException, AlreadyFullStationException;

}
