package projet.ControlStations;

import java.util.ArrayList;
import java.util.List;

import projet.Transports.Vehicle;

/**
 * a class to redistribute
 */
public class RedistributeClassic extends RedistributeStrategy{
    
    /**
     * defaukt contructor for a classic redistribute
     */
    public RedistributeClassic(){}; 

    /**
     * reditribute the currect vehicles + the stock between all the station
     * @param lst_stations the list of station
     * @param lst_stock the list of the vehicles in stock 
     * @param lst_vehicle the list of the vehicle in rent
     */
    public List<Vehicle> redistribute(List<Station> lst_stations, List<Vehicle> lst_stock, List<Vehicle> lst_vehicle){
        for(Station station : lst_stations) {
            station.clearLst();
        }
        lst_stock.clear();
        List<Vehicle> rentableVehcicle= new ArrayList<>(); 
        for(Vehicle veh : lst_vehicle) {
            if(veh.isRentable()) {
            rentableVehcicle.add(veh); 
            }
        }
        for (Vehicle veh : rentableVehcicle){
            Station worstStation= null; 
            int minVeh= Integer.MAX_VALUE;
            for (Station station : lst_stations){
                if (station.canAddTransport()){
                    if (station.getNbOfTransport() < minVeh){
                        minVeh= station.getNbOfTransport(); 
                        worstStation= station; 
                    }
                }
            } 
            if (worstStation != null){
                try{
                    worstStation.addTransport(veh);
                }
                catch (projet.Exceptions.AlreadyFullStationException e){
                    lst_stock.add(veh); 
                }
            }
            else{
                lst_stock.add(veh); 
            }
        }
        return lst_stock;

    } 
}
