package test.Transport.State;

import org.junit.jupiter.api.*;
import static org.junit.Assert.*;

import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.IncompatibleStateVehiculeException;
import projet.Exceptions.TransportNotInStationException;
import projet.Exceptions.VehicleNotAvailableException;
import projet.Transports.Bike;
import projet.Transports.Vehicle;

public class RentStateTest {
    
    private Vehicle v; 
    private Station station;  

    @BeforeEach
    public void before() throws VehicleNotAvailableException, TransportNotInStationException, AlreadyFullStationException{
        this.v = new Bike(0); 
        this.station = new Station(0,5); 
        station.addTransport(v);
        v.getState().rent(station);
    }

    @Test
    public void initializeStateTest(){
        assertFalse(v.getState().isAvailable());
        assertFalse(v.getState().isBroken());
    }

    @Test
    public void rentTest(){
        assertThrows(VehicleNotAvailableException.class, () -> {v.getState().rent(station);});
    }

    @Test
    public void backTest() throws IncompatibleStateVehiculeException, VehicleNotAvailableException, AlreadyFullStationException{
        v.getState().back(station); 
        assertTrue(v.getState().isAvailable());
        assertFalse(v.getState().isBroken());
    }

    @Test
    public void breakVTest(){
        v.getState().breakV();
        assertTrue(v.getState().isBroken());
        assertFalse(v.getState().isAvailable());
    }

}
