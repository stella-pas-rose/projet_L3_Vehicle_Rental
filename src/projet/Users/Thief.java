package projet.Users;
import projet.ControlStations.Station;
import projet.Exceptions.IncompatibleStateVehiculeException;
import projet.Exceptions.TransportNotInStationException;
import projet.Exceptions.VehicleNotStealableException;
import projet.Transports.Vehicle;
import projet.Users.Actions.ThiefAction;

/**
 * the thief user
 */
public class Thief extends User{

    /**
     * the action for a thief 
     */
    private ThiefAction thiefAction; 
    
    /**
     * create a thief
     * @param id his own id
     * @param name the thief name
     */
    public Thief(int id, String name){
        super(id, name);
        this.thiefAction = new ThiefAction(); 
    }

    /**
     * transdorm the thief into a string
     * @return the string
     */
    public String toString() {
        return super.toString() + " Thief | Stole: " + this.getVehicle();
    }

    /**
     * the thief action
     * @param vehicle the vehicle to steal 
     * @throws IncompatibleStateVehiculeException if the vehicle is in the wrong state
     * @throws TransportNotInStationException if the vehicle isn't in the given station
     * @throws VehicleNotStealableException if the vehicle can't be stolen 
     */
    public void action(Vehicle vehicle, Station station) throws IncompatibleStateVehiculeException, VehicleNotStealableException, TransportNotInStationException{
        this.thiefAction.act(this, vehicle, station);
        this.vehicle = vehicle;
    }
}
