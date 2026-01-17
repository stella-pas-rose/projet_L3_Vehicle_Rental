package projet.Users;
import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.IncompatibleStateVehiculeException;
import projet.Exceptions.TransportNotInStationException;
import projet.Transports.Vehicle;
import projet.Users.Actions.MaintenerAction;

/**
 * The maintener user 
 */
public class Maintener extends User{

    /**
     * the single action a maintener can do 
     */
    private MaintenerAction maintenerAction; 

    /**
     * build a maintener 
     * @param id the id 
     * @param name the maintener s name
     */
    public Maintener(int id, String name) {
        super(id, name);
        this.maintenerAction = new MaintenerAction(); 
    }

    /**
     * transform a maintener into a string
     */
    public String toString() {
        return super.toString() + " Maintainer";
    }
    
    /**
     * try to repear the vehicle in this station
     * @param vehicle the vehicle to repear
     * @param station the location
     * @throws IncompatibleStateVehiculeException if the vehicle is in the wrong state
     * @throws AlreadyFullStationException if the station is already full
     * @throws TransportNotInStationException if the vehicle you re searching for is not in the station
     */
    public void action(Vehicle vehicle, Station station) throws IncompatibleStateVehiculeException, TransportNotInStationException, AlreadyFullStationException{
        this.maintenerAction.act(this, vehicle, station);
    }

}
