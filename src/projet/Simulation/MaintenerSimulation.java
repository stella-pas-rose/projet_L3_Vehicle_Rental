package projet.Simulation;

import projet.ControlStations.ControlCenter;
import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.IncompatibleStateVehiculeException;
import projet.Exceptions.TransportNotInStationException;
import projet.Transports.Vehicle;
import projet.Users.Maintener;

/**
 * the simulation for a maintener
 */
public class MaintenerSimulation extends SimulationElement{

    /**
     * the maintener to simulate
     */
    private Maintener maintener;
    /**
     * the number of days left for a task
     */ 
    private int days_left; 
    /**
     * the vehicle the maintener currently repairing
     */
    private Vehicle currentVehicleToRepair; 
    /**
     * the station where the vehicle comes from
     */
    private Station originalStation; 

    /**
     * Build a simulation for a maintener
     * @param controlCenter the control center
     * @param maintener the maintener
     */
    public MaintenerSimulation(ControlCenter controlCenter, Maintener maintener){
        super(controlCenter); 
        this.maintener= maintener; 
        this.days_left= -1; 
        this.originalStation= null; 
        this.currentVehicleToRepair= null; 
    }

    /**
     * if the maintener doesn't have a task already, search for a vehicle to repair, if one is found, start repairing it (it will take 2 days)
     * if the maintener already have a task, continue to worl on the task
     * @throws TransportNotInStationException if the vehicle is not in the station
     * @throws AlreadyFullStationException if the station is already full
     */
    public void act() throws TransportNotInStationException, AlreadyFullStationException {
        if (this.days_left < 0 && !this.controlCenter.getListOfBrokenTransport().isEmpty()) {
            Station sourceStation = null;
            Vehicle vehicleToRepair = null;
            for (Station station : this.controlCenter.getListStation()) {
                if (!station.getBrokenVehicles().isEmpty()) {
                    vehicleToRepair = station.getBrokenVehicles().get(0); 
                    sourceStation = station;
                    break; 
                }
            }
            if (vehicleToRepair != null) {
                this.currentVehicleToRepair = vehicleToRepair;
                this.originalStation= sourceStation; 
                try {
                    this.maintener.action(this.currentVehicleToRepair, sourceStation); 
                    this.days_left = 2; 
                } catch (IncompatibleStateVehiculeException e) {
                    System.out.println("A problem occur while putting the vehicle under maintenance");
                }
            }
        }
        else if (this.days_left == 0 && this.currentVehicleToRepair != null) {
            Station returnStation = this.originalStation;
            if (returnStation!= null && !returnStation.canAddTransport()){
                returnStation= null; 
                for (Station station : this.controlCenter.getListStation()) {
                    if (station.getBrokenVehicles().contains(this.currentVehicleToRepair)) {
                        if (station.canAddTransport()){
                            returnStation = station;
                            break;
                        }
                    }
                }
            }
            if (returnStation != null) {
                try {
                    this.maintener.action(this.currentVehicleToRepair, returnStation);
                    this.currentVehicleToRepair = null;
                    this.originalStation= null; 
                    this.days_left = -1;
                } catch (IncompatibleStateVehiculeException e) {
                    System.out.println("A problem occur while repairing the vehicle");
                }
            }
        }
        else if (this.days_left > 0) {
            this.days_left--;
        }
    }
}
