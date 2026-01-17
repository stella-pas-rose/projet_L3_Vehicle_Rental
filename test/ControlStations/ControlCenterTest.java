package test.ControlStations;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;



import projet.ControlStations.ControlCenter;
import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Transports.Bike;
import projet.Transports.Vehicle;

public class ControlCenterTest {
    
    private ControlCenter controlcenter;
    private List<Station> station;
    private List<Vehicle> vehicle;

    @BeforeEach
    public void before(){
        ControlCenter.reset();
        this.controlcenter = ControlCenter.getInstance();
        Bike bike1 = new Bike(0);
        Bike bike2 = new Bike(1);
        this.vehicle = new ArrayList<>();
        this.vehicle.add(bike1);
        this.vehicle.add(bike2);

        Station st1 = new Station(0, 20);
        this.station = new ArrayList<>();
        this.station.add(st1);
    }  

    @Test
    public void initializeControlCenterTest(){
        assertEquals(ControlCenter.getInstance(), controlcenter);
    }
    
    @Test 
    public void testAddTransportToList(){
        controlcenter.addTransportToList(vehicle.get(0));
        controlcenter.addTransportToList(vehicle.get(1));
        assertEquals(controlcenter.getListTransport(), vehicle);
    } 
     
    @Test 
    public void testAddStation(){
        controlcenter.addStationsToList(station.get(0));
        assertEquals(controlcenter.getListStation(), station);
    }  

    @Test 
    public void getListBrokenTest() throws AlreadyFullStationException{
        assertEquals(new ArrayList<>(), controlcenter.getListOfBrokenTransport());
        controlcenter.addStationsToList(this.station.get(0));
        controlcenter.addTransportToStation(this.vehicle.get(0), this.station.get(0));
        int borne = this.vehicle.get(0).getPv();
        for(int i=0; i<borne; i++){
            this.vehicle.get(0).decreaseHP();
        }
        this.station.get(0).addBrokenTransport(this.vehicle.get(0));
        List<Vehicle> lsttemp = new ArrayList<>();
        lsttemp.add(this.vehicle.get(0));
        assertEquals(controlcenter.getListOfBrokenTransport(), lsttemp);
    }  

    @Test 
    public void testAddToStation() throws AlreadyFullStationException{
        controlcenter.addStationsToList(this.station.get(0));
        controlcenter.addTransportToStation(this.vehicle.get(0), this.station.get(0));
        List<Vehicle> lsttemp = new ArrayList<>();
        lsttemp.add(this.vehicle.get(0));
        assertEquals(lsttemp, controlcenter.getListTransport());
        assertEquals(lsttemp, this.station.get(0).getTransports());
    }  

    @Test 
    public void testRemoveVehicle(){
        controlcenter.addTransportToList(this.vehicle.get(0));
        List<Vehicle> lsttemp = new ArrayList<>();
        lsttemp.add(this.vehicle.get(0));
        assertEquals(lsttemp, controlcenter.getListTransport());
        controlcenter.removeTransportFromList(this.vehicle.get(0));
        assertEquals(new ArrayList<>(), controlcenter.getListTransport());
    }  

    @Test 
    public void testCountains(){
        assertFalse(controlcenter.countainsTransport(this.vehicle.get(0)));
        controlcenter.addTransportToList(this.vehicle.get(0));
        assertFalse(!controlcenter.countainsTransport(this.vehicle.get(0)));
    }  

    @Test 
    public void testReceiveInfo(){
        MockControlCenter mock = new MockControlCenter();
        assertEquals(0, mock.cpt);
        mock.redistribute();
        assertEquals(1, mock.cpt);
        mock.addStationsToList(this.station.get(0));
        assertEquals(2, mock.cpt);
    }  

    private class MockControlCenter extends ControlCenter{

        private int cpt = 0;

        public MockControlCenter(){
            super(new ArrayList<>(), new ArrayList<>());
        } 

        public void receiveInfo(String message){
            this.cpt+=1;
            super.receiveInfo(message);
        } 
    } 
}
