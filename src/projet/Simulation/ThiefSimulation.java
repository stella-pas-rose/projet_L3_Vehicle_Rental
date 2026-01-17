package projet.Simulation;

import projet.ControlStations.ControlCenter;
import projet.ControlStations.Station;
import projet.Transports.Vehicle;
import projet.Users.Thief;

/**
 * the simulation for a thief
 */
public class ThiefSimulation extends SimulationElement {
    
    /**
     * the thief to simulate
     */
    private Thief thief;
    /**
     * the vehicle he stole
     */
    private Vehicle stolenVehicle;
    /**
     * the simulation
     */
    private Simulation simulation;

    /**
     * create a simulation for a thief
     * @param controlcenter the control center
     * @param thief the thief
     * @param sim the simulation
     */
    public ThiefSimulation(ControlCenter controlcenter, Thief thief, Simulation sim){
        super(controlcenter);
        this.thief = thief;
        this.simulation = sim;
        this.stolenVehicle = null;
    } 

    /**
     * act for a round, if he can, stole a vehicle 
     */
    public void act(){
        if(this.stolenVehicle==null){
            for(Station station : this.controlCenter.getListStation()){
                for(Vehicle veh : station.getTransports()){
                    if(veh.isStealable()){
                        try{
                            this.thief.action(veh, station);
                            this.simulation.removeVehicle(veh);
                            this.controlCenter.removeTransportFromList(veh);
                            this.stolenVehicle = veh;
                            System.out.println(this.thief);
                            return;
                        } catch (Exception e){
                            System.out.println("A problem occured while stealing the bike (The police was watching)");
                        } 
                    } 
                } 
            } 
        } else{
            return;
        } 
    } 


}
