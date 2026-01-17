package projet.Users.Actions;

import projet.ControlStations.Station;
import projet.Exceptions.VehicleNotAvailableException;
import projet.Transports.Vehicle;
import projet.Users.*;

/**
 * the customer action
 */
public class CustomerAction implements Actions<Customer>{

    /**
     * default contructor
     */
    public CustomerAction(){}

    /**
     * rent the vehicle in parameter if the user don't already have one, have enough credit
     * and the vehicle is available.
     * 
     * if the vehicle in parameter is the one the user is actually renting, try to give it back. 
     * @param customer the customer
     * @param v the vehicle
     * @throws VehicleNotAvailableException if the vehicle is not available 
     */
    public void act( Customer customer , Vehicle v, Station station) throws VehicleNotAvailableException {
        if (v!= null &&customer.getVehicle()== null && (customer.getCredit() >= v.getPrice()) && v.isRentable()){
            try {
                v.getState().rent(station);
                customer.pay(v.getPrice());
                customer.setVehicle(v);

                System.out.println("=> "+ customer.getName() + "( "+ customer.getCredit() +" ) rent vehicle "+ v.getId()+ " from station "+ station.getId()+ " | "+ v.toString());
            } catch (Exception e) {
                throw new  VehicleNotAvailableException(); 
            }
        }
        else {
            if(customer.getVehicle()!=null && station.canAddTransport()) {
                Vehicle vehicletoReturn= customer.getVehicle(); 
                try {
                    vehicletoReturn.getState().back(station);
                    customer.setVehicle(null);
                    System.out.println("=> "+ customer.getName() + " give back "+ vehicletoReturn.getId()+ " from station "+ station.getId() + " | "+ vehicletoReturn.toString());
                } catch (Exception e) { 
                    e.printStackTrace();
                } 
            }
                
            
        }
    }
    
}
