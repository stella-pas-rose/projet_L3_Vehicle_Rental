package test.Users;
import org.junit.jupiter.api.*;


import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.VehicleNotAvailableException;
import projet.Transports.Bike;
import projet.Transports.Vehicle;
import projet.Users.Customer;

import static org.junit.Assert.*; 

public class CustomerTest {

    private Vehicle vehicle; 
    private Customer customer; 
    private Station station; 

    @BeforeEach
    public void before() throws AlreadyFullStationException{
        this.vehicle = new Bike(0); 
        this.station = new Station(0, 5); 
        station.addTransport(vehicle);
        this.customer= new Customer(0, "moustache", 10.0); 
    }
    
    @Test
    public void initializeCustomerTest(){
        assertEquals(this.customer.getCredit(), 10.0, 0);
        this.customer.pay(5.0); 
        assertEquals(this.customer.getCredit(), 10.0-5.0, 0); 
    }

    @Test
    public void tryToAct() throws VehicleNotAvailableException{
        double ogMoney = this.customer.getCredit(); 
        this.customer.action(this.vehicle, this.station); 
        assertEquals(this.customer.getVehicle(), this.vehicle);
        assertEquals(this.customer.getCredit(), ogMoney - this.vehicle.getPrice(), 0); 
    }

    @Test
    public void giveBackTheVehicle() throws VehicleNotAvailableException {
        this.customer.action(vehicle, station);
        this.customer.action(vehicle, station); 
        assertEquals(this.customer.getVehicle(), null); 
        assertTrue(this.vehicle.isRentable()); 
    }

    

}
