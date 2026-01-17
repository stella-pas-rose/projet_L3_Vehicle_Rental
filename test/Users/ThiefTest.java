package test.Users;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.*;

import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.IncompatibleStateVehiculeException;
import projet.Exceptions.TransportNotInStationException;
import projet.Exceptions.VehicleNotStealableException;
import projet.Transports.Bike;
import projet.Transports.Vehicle;
import projet.Users.Thief;

public class ThiefTest {

    private Thief thief;
    private Vehicle veh;
    private Station station;

    @BeforeEach
    public void before(){
        this.thief = new Thief(0,"Moustache");
        this.veh = new Bike(0);
        this.station = new Station(0, 20);
    }  

    @Test 
    public void testAction() throws AlreadyFullStationException, IncompatibleStateVehiculeException, VehicleNotStealableException, TransportNotInStationException{
        station.addTransport(veh);
        veh.setStealable(true);
        thief.action(veh, station);
        assertTrue(thief.getVehicle()==veh);
        assertFalse(station.countainsTransport(veh));
    }  
    
    
}
