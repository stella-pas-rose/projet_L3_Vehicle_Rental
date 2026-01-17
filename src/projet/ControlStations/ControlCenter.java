package projet.ControlStations;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import projet.Exceptions.AlreadyFullStationException;
import projet.Transports.Vehicle;

/**
 * The control center
 */
public class ControlCenter {

    /**
     * instance of the control center
     */
    private static ControlCenter instance = null;
    /**
     * a list that contains every vehicle
     */
    private List<Vehicle> ListTransport;
    /**
     * a list that contain every station
     */
    private List<Station> ListStation; 
    /**
     * a writer
     */
    private FileWriter writer;
    /**
     * a list to store vehicles in between state
     */
    private List<Vehicle> storage;
    /**
     * a redistribute strategy 
     */
    private RedistributeStrategy strategy = new RedistributeClassic();

    /**
     * create a ControlCenter where we can manage all the Transports
     * @param Lt the list of vehicles
     * @param Ls the list of stations
     */
    protected ControlCenter(List<Vehicle> Lt, List<Station> Ls){
        this.ListStation = Ls; 
        this.ListTransport = Lt; 
        this.storage = new ArrayList<>();
        try {
            this.writer = new FileWriter("logs.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns the list of stations connected to the control center.
     * @return the list of station
     */
    public List<Station> getListStation() {
        return this.ListStation;
    }

    /**
     * Return the list of transports supervised by the control center
     * @return the list of vehicles
     */
    public List<Vehicle> getListTransport()  {
        return this.ListTransport;
    }

    /**
     * Return the list of broken vehicle
     * @return the list of broken vehicles
     */
    public List<Vehicle> getListOfBrokenTransport(){
        List<Vehicle> res = new ArrayList<>(); 
        for (Station s : this.ListStation){
            res.addAll(s.getBrokenVehicles()); 
        }
        return res; 
    }

    /**
     * add a transport to the list of transport
     * @param trs the vehicle
     */
    public void addTransportToList(Vehicle trs) {
        this.ListTransport.add(trs);
    }

     /**
     * Remove the Transport from the list of known transports.
     * @param trs the vehicle
     */
    public void removeTransportFromList(Vehicle trs) {
        this.ListTransport.remove(trs);
        /* Private car très peu utilisée et surtout seulement dans cette classe. */
    }

    /**
     * add a station to the list of station
     * @param st the station
     */
    public void addStationsToList(Station st){
        this.ListStation.add(st);
        /* On envoie un message pour notifier l'ajout */
        this.receiveInfo("Station of id " + st.getId() + " added");
    }

    /**
     * add a given vehicle to a given station
     * @param trs the vehicle
     * @param st the station
     * @throws AlreadyFullStationException throw if the station is full
     */
    public void addTransportToStation(Vehicle trs, Station st) throws AlreadyFullStationException {
        if(!this.ListTransport.contains(trs)){
            this.addTransportToList(trs);
        }  
        st.addTransport(trs);
        /* addTransport envoie déjà la notification donc pas besoin de la doubler. */
        }


    /**
     * Return true if the list of transport contains the transport in parameter
     * @param trs the vehicle
     * @return true is the vehicle exist for the control center, false otherwise
     */
    public boolean countainsTransport(Vehicle trs) {
        return(this.ListTransport.contains(trs));
    }

    /**
     * redistribute all the vehicles in every station
     */
    public void redistribute() {
        System.out.println("Redistribute");
        this.receiveInfo("Redistribute en cours");
        this.storage = this.strategy.redistribute(this.ListStation,this.storage,this.ListTransport);
    }

    /**
     * receive a message
     * @param message the message
     */
    public void receiveInfo(String message) {
        try {
            this.writer.append(message + "\n");
            this.writer.flush();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * create a instance of the control center
     * @return the control center
     */
    public static ControlCenter getInstance() {
        if(instance == null) {
            instance = new ControlCenter(new ArrayList<>(), new ArrayList<>());
        } return instance;
    }

    public static void reset() {
        instance = null;
    }

    
}