package projet.ControlStations;

import java.util.List;

import projet.Transports.Vehicle;

/**
 * a strategy for redistribute action
 */
public abstract class RedistributeStrategy {
    
    /**
     * default constructor
     */
    protected RedistributeStrategy() {}

    /**
     * redistribute all the vehicle in different stations
     * @param lst_stations all the stations
     * @param lst_stock the stock of vehicles
     * @param lst_vehicle all the vehicles
     * @return a list of vehicle 
     */
    public abstract List<Vehicle> redistribute(List<Station> lst_stations, List<Vehicle> lst_stock, List<Vehicle> lst_vehicle);

}
