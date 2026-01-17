package projet.Simulation;

import projet.ControlStations.ControlCenter;
import projet.Transports.Vehicle;

/**
 * the simulation of a vehicle
 */
public class VehicleSimulation extends SimulationElement{
    /**
     * the vehicle to simulate
     */
    private Vehicle vehicle; 
    /**
     * the static day
     */
    private int staticDay; 

    /**
     * the simulation for a vehicle, build it with a given control center and a given vehicle
     * @param controlCenter the control center
     * @param vehicle the vehicle
     */
    public VehicleSimulation(ControlCenter controlCenter, Vehicle vehicle){
        super(controlCenter); 
        this.vehicle = vehicle; 
        this.staticDay= 0; 
    }

    /**
     * return the simulated vehicle
     * @return the vehicle
     */
    public Vehicle getVehicle(){
        return this.vehicle;
    } 

    /**
     * do the action for a round
     */
    public void act() {
        if (this.staticDay>= 2){
            this.vehicle.setStealable(true);
        }
        else if (this.vehicle.isRentable()){
            this.staticDay++; 
        }
        else{
            this.staticDay= 0; 
            this.vehicle.setStealable(false);
        }
    }

}
