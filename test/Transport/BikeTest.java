package test.Transport;

import org.junit.jupiter.api.*;

import projet.Transports.*;
import projet.Transports.Decorator.*;
import projet.Transports.State.AvailableState;

import static org.junit.Assert.*; 

import java.util.ArrayList;
import java.util.List;

public class BikeTest {
    
    private Vehicle bike; 

    @BeforeEach
    public void before(){
        this.bike= new Bike(0);
    }

    @Test
    public void getTest(){
        assertEquals(5.0, this.bike.getPrice(), 0);
        assertEquals(0, this.bike.getId());
        assertEquals(5, this.bike.getPv());
        assertTrue(this.bike.getState() instanceof AvailableState); 
        assertTrue(this.bike.isRentable()); 
    }

    @Test
    public void decorateTest(){
        Vehicle decorateBike= new Basket(this.bike); 
        //vérification sur le prix
        assertEquals(5.0+1.50, decorateBike.getPrice(), 0);
        //vérification sur la liste de décorateurs
        List<String> expectedDecorations= new ArrayList<>();
        expectedDecorations.add("Basket");
        assertEquals(decorateBike.getCurrentDecorations(), expectedDecorations );
    }

    @Test
    public void manyDecorationTest(){
        Vehicle manyDecorationBike= new Basket( new Electric( new LuggageRack(this.bike)));
        //vérification sur les prix
        double expectedPrice= 5.0+1.50+4.5+0.50;
        assertEquals(expectedPrice, manyDecorationBike.getPrice(), 0);
        //vérification sur les décorations
        List<String> expectedDecorations= new ArrayList<>();
        expectedDecorations.add("Luggage Rack");
        expectedDecorations.add("Electric");
        expectedDecorations.add("Basket");
        assertEquals(expectedDecorations, manyDecorationBike.getCurrentDecorations());
    }

}
