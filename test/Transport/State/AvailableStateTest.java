package test.Transport.State;

import org.junit.jupiter.api.*;
import static org.junit.Assert.*;

import projet.ControlStations.Station;
import projet.Exceptions.*;
import projet.Transports.Bike;
import projet.Transports.Vehicle;
import projet.Transports.State.AvailableState;

public class AvailableStateTest {
    
    private Vehicle v; 
    private AvailableState s; 
    private Station station; 

    @BeforeEach
    public void before() throws AlreadyFullStationException{
        this.v = new Bike(0); 
        this.s = new AvailableState(v); 
        this.station = new Station(0, 5);
        station.addTransport(v);
    }

    @Test
    public void initializeStateTest(){
        assertTrue(s.isAvailable());
        assertFalse(s.isBroken()); 
    }

    @Test
    public void rentTest() throws TransportNotInStationException, AlreadyFullStationException{
        station.addTransport(v);
        s.rent(station);
        assertFalse(s.isAvailable()); 
    }

    @Test
    public void backTest() throws IncompatibleStateVehiculeException{
        assertThrows(IncompatibleStateVehiculeException.class, () -> {s.back(station);});
    }

    @Test
    public void breakVTest(){
        s.breakV();
        assertTrue(s.isBroken());
        assertFalse(s.isAvailable()); 
    }

}
