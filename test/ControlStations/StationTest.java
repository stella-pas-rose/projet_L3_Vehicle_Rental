package test.ControlStations;  

import org.junit.jupiter.api.*;
import static org.junit.Assert.*; 

import java.util.ArrayList;
import java.util.List;



import projet.ControlStations.Station;
import projet.Exceptions.*;
import projet.Transports.*; 


public class StationTest {
    
    private Station s; 

    @BeforeEach
    public void before(){
        this.s = new Station(0, 3);
    }

    @Test
    public void getTest(){
        assertEquals(0, s.getId());
        assertEquals(3, s.getCapacity());
        assertEquals(new ArrayList<>(), s.getTransports());
        assertEquals( s.getCapacity(), s.getAvailableCapacity());
        assertEquals( 0, s.getNbOfTransport());
    }

    @Test
    public void addTransportTest() throws AlreadyFullStationException{
        Bike b1= new Bike(0);
        Bike b2= new Bike(1);
        s.addTransport(b1);
        assertTrue(s.countainsTransport(b1));
        assertFalse(s.countainsTransport(b2));
        assertEquals(1, s.getNbOfTransport());
        assertEquals(s.getCapacity()-1 , s.getAvailableCapacity());
        List<Vehicle> expectedList= new ArrayList<>();
        expectedList.add(b1);
        assertEquals(expectedList, s.getTransports());
    }

    @Test
    public void addTransportExceptionTest() throws AlreadyFullStationException{
        Bike b1= new Bike(0);
        Bike b2= new Bike(1);
        Bike b3= new Bike(2);
        Bike b4 = new Bike(3);
        s.addTransport(b1);
        s.addTransport(b2);
        s.addTransport(b3);
        assertFalse(s.canAddTransport());
        assertThrows(AlreadyFullStationException.class, () -> {s.addTransport(b4);});
    }

    @Test
    public void removeTransportTest() throws AlreadyFullStationException, TransportNotInStationException{
        Bike b1= new Bike(0);
        s.addTransport(b1);
        s.removeTransport(b1);
        assertEquals(new ArrayList<>(), s.getTransports());
        assertEquals(s.getCapacity(), s.getAvailableCapacity());
    }

    @Test
    public void removeTransportExceptionTest(){
        Bike b1= new Bike(0);
        assertThrows(TransportNotInStationException.class, () -> {s.removeTransport(b1);});
    }

}
