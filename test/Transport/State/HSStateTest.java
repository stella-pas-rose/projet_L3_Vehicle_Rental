package test.Transport.State;

import org.junit.jupiter.api.*;
import static org.junit.Assert.*;

import projet.ControlStations.Station;
import projet.Exceptions.*;
import projet.Transports.Bike;
import projet.Transports.Vehicle;

public class HSStateTest {
    private Vehicle v; 
    private Station station; 

    @BeforeEach
    public void before(){
        this.v = new Bike(0);
        this.station = new Station(0,5); 
        v.getState().breakV();
    }

    
    @Test
    public void initializeStateTest(){
        assertFalse(v.getState().isAvailable());
        assertTrue(v.getState().isBroken()); 
    }

    @Test
    public void rentTest() throws VehicleNotAvailableException{
        assertThrows( VehicleNotAvailableException.class, () -> {v.getState().rent(null);});
    }

    @Test
    public void repearTest(){
        v.getState().repear();
        assertTrue(v.getState().isAvailable());
        assertFalse(v.getState().isBroken());
    }

    @Test
    public void backTest() throws VehicleNotAvailableException{
        assertThrows(VehicleNotAvailableException.class, () -> {v.getState().back(station);});
    }

}
