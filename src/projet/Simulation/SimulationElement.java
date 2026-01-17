package projet.Simulation;

import projet.ControlStations.ControlCenter;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.TransportNotInStationException;

/**
 * the simulation for differents elements
 */
public abstract class SimulationElement {
    
    /**
     * the control center
     */
    protected ControlCenter controlCenter; 
    
    /**
     * build a simulation for a specific elements
     * @param controlCenter the control center
     */
    public SimulationElement(ControlCenter controlCenter){
        this.controlCenter = controlCenter; 
    }

    /**
     * act for a round
     * @throws TransportNotInStationException of the vehicle isn't in the station
     * @throws AlreadyFullStationException if the station is full 
     */
    public abstract void act() throws TransportNotInStationException, AlreadyFullStationException;

}
