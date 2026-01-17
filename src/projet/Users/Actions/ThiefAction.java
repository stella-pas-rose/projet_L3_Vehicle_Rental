package projet.Users.Actions;

import projet.ControlStations.Station;
import projet.Exceptions.IncompatibleStateVehiculeException;
import projet.Exceptions.TransportNotInStationException;
import projet.Exceptions.VehicleNotStealableException;
import projet.Transports.Vehicle;
import projet.Users.Thief;

/**
 * the thief action
 */
public class ThiefAction implements Actions<Thief>{

    /**
     * constructs a ThiefAction object
     */
    public ThiefAction() {}; 

    /**
     * try to steal the vehicle, if it's not available, do nothing
     * @throws IncompatibleStateVehiculeException  if it's not the good state
     * @throws TransportNotInStationException  if the vehicle isn't in the given station
     * @throws VehicleNotStealableException  if the vehicle can't be stolen 
     */
    public void act(Thief thief, Vehicle v, Station station) throws IncompatibleStateVehiculeException, VehicleNotStealableException, TransportNotInStationException {
        v.getState().steal(station);
    }
    
}
