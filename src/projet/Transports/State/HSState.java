package projet.Transports.State;

import projet.ControlStations.Station;
import projet.Exceptions.TransportNotInStationException;
import projet.Exceptions.VehicleNotAvailableException;
import projet.Exceptions.VehicleNotStealableException;
import projet.Transports.Vehicle;

/**
 * out of service state 
 */
public class HSState extends State{
    
    /**
     * put a out of service state to the vehicle 
     * @param vehicle the vehicle 
     */
    public HSState(Vehicle vehicle) {
        super(vehicle);
        this.available= false;
        this.isBroken= true; 
        this.stealable= false; 
    }

    /**
     * repear the broken vehicle 
     */
    public void repear(){
        this.isBroken= false; 
        vehicle.fullHP();
        vehicle.setState(new AvailableState(vehicle));
    }

    /**
     * try to rent but it's broken, so throw an exception
     * @param station the station
     * @throws VehicleNotAvailableException because the vehicle is broken
     */
    public void rent(Station station) throws VehicleNotAvailableException{
        throw new VehicleNotAvailableException("the vehicle is currently broken"); 
    }

    /**
     * try to give back the vehicle, but it's still broken 
     * @param station the station
     * @throws VehicleNotAvailableException because the vehicule is still broken 
     */
    public void back(Station station) throws VehicleNotAvailableException{
        throw new VehicleNotAvailableException("the vehicle is currently broken"); 
    }

    /**
     * what this vehicle did to you??? please stop destroying it??? 
     * @throws IncompatibleClassChangeError let him alone
     */
    public void breakV() throws IncompatibleClassChangeError{
        throw new IncompatibleClassChangeError("the vehicle is already broken, please give it some rest..."); 
    }

    @Override
    public void steal(Station station) throws VehicleNotStealableException, TransportNotInStationException {
        throw new VehicleNotStealableException("the vehicle is currently out of service, you can't steal it"); 
    }
}


