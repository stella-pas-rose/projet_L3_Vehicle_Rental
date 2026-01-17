package projet.ControlStations;

/**
 * a station to send message 
 */
public class ObserverStation {

    /**
     * default cxonstructor
     */
    protected ObserverStation(){}

    /**
     * notify the controle center
     * @param message the notification you want to send 
     */
    public static void notify(String message) {
        ControlCenter controlCenter = ControlCenter.getInstance();
        controlCenter.receiveInfo(message);
    }
    
}
