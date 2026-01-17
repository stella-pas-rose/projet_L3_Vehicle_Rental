package projet.Users.Actions;

import projet.ControlStations.ObserverStation;
import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.IncompatibleStateVehiculeException;
import projet.Exceptions.TransportNotInStationException;
import projet.Transports.Vehicle;
import projet.Users.Maintener;

/**
 * the maintener action
 */
public class MaintenerAction implements Actions<Maintener>{

    /**
     * default constructor
     */
    public MaintenerAction(){}

    /**
     * Fix a broken bike
     * @param maintener the maintener 
     * @param v , the vehicle to repair 
     * @throws IncompatibleStateVehiculeException if the vehicle is in the wrong state
     * @throws TransportNotInStationException if the vehicle is not in the station
     * @throws AlreadyFullStationException  if the station is already full
     */
    public void act(Maintener maintener, Vehicle v, Station station) throws IncompatibleStateVehiculeException, TransportNotInStationException, AlreadyFullStationException {
        if (v.isBroken() && maintener.getVehicle()==null){
            if (station == null){
                return; 
            }
            station.removeBrokenTransport(v);
            maintener.setVehicle(v);
            ObserverStation.notify("Maintener " + maintener.getId() + " start repairing the vehicle " + v.getId());
            System.out.println("=> Maintener " + maintener.getId() + " start repairing the vehicle " + v.getId()); 
        }
        else if (maintener.getVehicle()== v && v.isBroken()){
            v.getState().repear();
            if (station==null){
                return;
            }
            station.addTransport(v);
            maintener.setVehicle(null);
            ObserverStation.notify("Vehicle " + v.getId() + " repaired by Maintainer " + maintener.getId());
            System.out.println("=> Maintener " + maintener.getId() + " repaired the vehicle " + v.getId()); 
        }
    }

}
