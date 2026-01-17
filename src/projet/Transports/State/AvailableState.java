package projet.Transports.State;

import projet.ControlStations.Station;
import projet.Exceptions.*;
import projet.Transports.Vehicle;

/**
 * the state where a vehicle is available to rent 
 */
public class AvailableState extends State{

    /**
     * put the vehicle on a available state 
     * @param vehicle the vehicle 
     */
    public AvailableState(Vehicle vehicle) {
        super(vehicle);
    }

    /**
     * rent the vehice from the station
     * @param station the station
     * @throws TransportNotInStationException if the vehicle isn't in this station 
     */
    public void rent(Station station) throws TransportNotInStationException {
        station.removeTransport(vehicle);
        this.available= false;
        this.stealable= false; 
        this.vehicle.setState(new RentState(this.vehicle));
    }

    /**
     * try to give back a vehicle but throw an exception (it doesn't make sense in this state)
     * @param station the station
     * @throws IncompatibleStateVehiculeException wrong state change
     */
    public void back(Station station) throws IncompatibleStateVehiculeException{
        throw new IncompatibleStateVehiculeException("you can't give back a vehicle who isn't rented"); 
    }

    /**
     * break the vehicle 
     */
    public void breakV() {
        this.isBroken= true;
        this.available= false; 
        vehicle.setState(new HSState(vehicle));
    }

    /**
     * repear the vehicle 
     */
    public void repear() {}

    public void steal(Station station) throws VehicleNotStealableException, TransportNotInStationException {
        if (this.isStealable()){
            station.removeTransport(vehicle);
        }
        else{
            throw new VehicleNotStealableException("the vehicle isn't stealable"); 
        }
    } 

    
}
