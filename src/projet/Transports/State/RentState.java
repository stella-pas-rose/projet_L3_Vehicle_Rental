package projet.Transports.State;

import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.TransportNotInStationException;
import projet.Exceptions.VehicleNotAvailableException;
import projet.Exceptions.VehicleNotStealableException;
import projet.Transports.Vehicle;

/**
 * State for when a vehicle is currently rented 
 */
public class RentState extends State {

    /**
     * build the default value for a vehicle of this state 
     * @param vehicle the vehicle with this state 
     */
    public RentState(Vehicle vehicle) {
        super(vehicle);
        this.available= false; 
        this.isBroken= false; 
        this.stealable= false; 
    }

    public void rent(Station station) throws VehicleNotAvailableException{
        throw new VehicleNotAvailableException(vehicle.getId() + " is not available"); 
    }

    public void back(Station station) throws AlreadyFullStationException {
        this.vehicle.decreaseHP();
        if (this.vehicle.getPv() <= 0){
            station.addBrokenTransport(vehicle);
            System.out.println(station.getBrokenVehicles());
            this.breakV();
        }
        else{
            station.addTransport(vehicle);
            this.available= true; 
            vehicle.setState((new AvailableState(vehicle)));
        }
    }

    public void breakV() {
        this.isBroken= true; 
        this.stealable= false; 
        vehicle.setState(new HSState(vehicle));
    }

    @Override
    public void repear() {
    }

    public void steal(Station station) throws VehicleNotStealableException, TransportNotInStationException {
        throw new VehicleNotStealableException("the vehicle is currently on rent, you can't steal it"); 
    }
    
}
