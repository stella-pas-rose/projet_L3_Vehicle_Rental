package projet.Simulation;
import java.util.ArrayList;
import java.util.List;

import projet.ControlStations.ControlCenter;
import projet.ControlStations.Station;
import projet.Exceptions.AlreadyFullStationException;
import projet.Exceptions.TransportNotInStationException;
import projet.Transports.Bike;
import projet.Transports.Vehicle;
import projet.Users.Customer;
import projet.Users.Maintener;
import projet.Users.Thief;
import projet.Users.User;
import java.util.Scanner;


/**
 * Simulate the rent and the simple and precious life of some vehicles and users, 
 * sometime they broke, but one day they will come back
 * sometime evil users stole them, and they will not come back (and thats ok) 
 */
public class Simulation {
    
    /**
     * the control center 
     */
    private ControlCenter controlCenter;
    /**
     * the number of station choosen by the user
     */
    private int nbStation;
    /**
     * the number of vehicle choosen by the user
     */
    private int nbVehicles;
    /**
     * the number of customer choosen by the user
     */
    private int nbCustomers;
    /**
     * the number of thief choosen by the user
     */
    private int nbThief;
    /**
     * the number of maintener choosen by the user
     */
    private int nbMaintener;
    /**
     * the list of station to simulate
     */
    private List<StationSimulation> lst_stations;
    /**
     * the list of vehicle to simulate
     */ 
    private List<VehicleSimulation> lst_vehicle; 
    /**
     * the list of user in the simulation
     */
    private List<User> lst_user; 
    /**
     * the list of thief to simulate
     */
    private List<ThiefSimulation> lst_thief;
    /**
     * the list of maintener to simulate
     */
    private List<MaintenerSimulation> lst_maintener;
    /**
     * the list of vehicle simulation who has been stolen
     */
    private List<VehicleSimulation> lst_stolenVehicle;


    /**
     * create a simulation with a given number of station, vehicle, customers, thief, maintener
     * @param nbStation the number of station
     * @param nbVehicles the number of vehicles
     * @param nbCustomers the number of customers
     * @param nbThief the number of thied
     * @param nbMaintener the number of maintener
     */
    public Simulation(int nbStation, int nbVehicles, int nbCustomers, int nbThief, int nbMaintener){
        this.controlCenter = ControlCenter.getInstance();

        this.nbStation= nbStation; 
        this.nbVehicles= nbVehicles; 
        this.nbCustomers= nbCustomers; 
        this.nbThief= nbThief; 
        this.nbMaintener= nbMaintener; 

        this.lst_stations = new ArrayList<>();
        this.lst_vehicle = new ArrayList<>();
        this.lst_user = new ArrayList<>();
        this.lst_thief = new ArrayList<>();
        this.lst_maintener = new ArrayList<>();
        this.lst_stolenVehicle = new ArrayList<>();

        for(int i=0; i < this.nbStation; i++){
            Station station = new Station(i,20); /*On peut mettre ça en random */
            StationSimulation stasim = new StationSimulation(controlCenter, station);
            lst_stations.add(stasim);
            controlCenter.addStationsToList(station);
        } 
        for(int j=0; j<this.nbVehicles; j++){
            Bike bike = new Bike(j);
            VehicleSimulation vehicle = new VehicleSimulation(controlCenter, bike);
            lst_vehicle.add(vehicle);
            controlCenter.addTransportToList(bike);
        } 

        controlCenter.redistribute();

        for(int k=0; k<this.nbCustomers; k++){
            this.lst_user.add(new Customer(k,RandomNameGenerator.generateName(),5000.0));
        } 
        for(int l=0; l<this.nbThief; l++){
            Thief thief = new Thief(l,RandomNameGenerator.generateName());
            this.lst_thief.add(new ThiefSimulation(controlCenter, thief, this));
        } 
        for(int m=0; m<this.nbMaintener; m++){
            Maintener maint = new Maintener(m, RandomNameGenerator.generateName());
            this.lst_maintener.add(new MaintenerSimulation(controlCenter, maint));
        } 

    }

    /**
     * run the simulation loop
     * @throws TransportNotInStationException if you re searching for a vehicle who s not in the station
     * @throws AlreadyFullStationException if you try to put back a vehicle in a full station
     */
    public void runSimulation() throws TransportNotInStationException, AlreadyFullStationException{
        Scanner scan = new Scanner(System.in);
        System.out.println("To start the simulation, press enter");
        String rep = scan.nextLine();

        while(!rep.equals("Stop")) {
            System.out.println("----------------------------------------------------");
            for(User user : this.lst_user) {
                try {
                    if((int)(Math.random()*2) == 1) {
                        StationSimulation stSim = this.lst_stations.get((int)(Math.random()*this.nbStation));
                        Station st = stSim.getStation();
                        Vehicle veh = null;
                        if(st.getNbOfTransport()!=0){
                            veh = st.getTransports().get((int)(Math.random()*st.getNbOfTransport()));
                        }
                        user.action(veh, st);
                    } 
                } catch(Exception e) {
                    continue;
                }
            }
            for(MaintenerSimulation maint : lst_maintener){
                maint.act();
            }
            for(StationSimulation stasim : lst_stations){
                stasim.act();
            } 
            for(ThiefSimulation thief : this.lst_thief){
                thief.act();
            } 
            for(VehicleSimulation sim : lst_vehicle){
                sim.act();
            } 
            System.out.println("To stop the simulation, enter 'Stop'");
            rep = scan.nextLine();
        }
        scan.close();  
    }

    /**
     * remove a vehicle from the list of vehicle and add it to the list of stolen one
     * @param veh the vehicle
     */
    public void removeVehicle(Vehicle veh){
        for(VehicleSimulation vehSim : this.lst_vehicle){
            if(vehSim.getVehicle() == veh){
                this.lst_vehicle.remove(vehSim);
                this.lst_stolenVehicle.add(vehSim);
                return;
            } 
        } 
    } 

    /**
     * build a simulation and run the simulation loop
     * @param args the number of station, vehicles, customers, thiefs and mainteners
     * @throws TransportNotInStationException of the vehicle you re searching for is not in the station
     * @throws AlreadyFullStationException if the station is already full
     */
    public static void main(String[] args) throws TransportNotInStationException, AlreadyFullStationException {
        if(args.length != 5){
            System.out.println("Le programme doit être utilisé avec : Le nombre de stations, le nombre de véhicules, le nombre de customer, le nombre de thief, et le nombre de maintainer");
            return;
        } 

        // RECUPERATION DES ARGUMENTS
        int nb_stations = Integer.parseInt(args[0]);
        int nb_vehicle = Integer.parseInt(args[1]);
        int nb_customer = Integer.parseInt(args[2]);
        int nb_thief = Integer.parseInt(args[3]);
        int nb_maintainer = Integer.parseInt(args[4]);

        // AFFICHAGE PARAMETRES
        System.out.println("Generating a Simulation with " + nb_stations + " stations");
        System.out.println(nb_vehicle + " Vehicle");
        System.out.println(nb_customer + " Customer");
        System.out.println(nb_thief + " Thief");
        System.out.println(nb_maintainer + " Maintainer");

        Simulation simulation= new Simulation(nb_stations, nb_vehicle, nb_customer, nb_thief, nb_maintainer);
        System.out.println(simulation.lst_stations);

        simulation.runSimulation();
    }

}
