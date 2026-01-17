package projet.Simulation;

import projet.ControlStations.ControlCenter;
import projet.ControlStations.Station;

/**
 * a simulation for a station
 */
public class StationSimulation extends SimulationElement{

    /**
     * the station to simulate
     */
    private Station station; 
    /**
     * the count of static days 
     */
    private int staticDays; 

    /**
     * build the simulation for a given station
     * @param controlCenter the controlcenter
     * @param station the station
     */
    public StationSimulation(ControlCenter controlCenter, Station station) {
        super(controlCenter);
        this.station = station; 
        this.staticDays= 0; 
    }

    /**
     * return the station
     * @return the station
     */
    public Station getStation(){
        return this.station;
    }  

    /**
     * act for a round 
     */
    public void act() {
        System.out.println(this.toString()); 
        if (this.station.isEmpty()){
            this.staticDays--; 
        }
        else if (this.station.isFull()){
            this.staticDays++; 
        }
        else{
            this.staticDays=0; 
        }
        if (this.staticDays==2 || this.staticDays==-2){
            this.controlCenter.redistribute();
            this.staticDays=0;
        }
    }

    /**
     * transform the station into a string 
     */
    public String toString(){
        return this.station.toString();
    } 
    
}
