package test.Users;
import org.junit.jupiter.api.*;

import projet.ControlStations.Station;
import projet.Exceptions.IncompatibleStateVehiculeException;
import projet.Transports.Bike;
import projet.Transports.Vehicle;
import projet.Users.Maintener;

import static org.junit.Assert.*; 

public class MaintenerTest {
    
    private Vehicle vehicle; 
    private Maintener maintener; 
    private Station station; 

    @BeforeEach
    private void before(){
        this.vehicle = new Bike(0);
        this.station = new Station(0, 5); 
        this.maintener = new Maintener(0, "moustache"); 
    }

    @Test
    private void actionMaintenerTest() throws IncompatibleStateVehiculeException{
        this.vehicle.getState().breakV();
        assertTrue(this.vehicle.isBroken()); 
        try{ 
            this.maintener.action(this.vehicle, this.station); 
        } catch(Exception e){
            
        }   
        assertFalse(vehicle.isBroken()); 
    }

    


}
