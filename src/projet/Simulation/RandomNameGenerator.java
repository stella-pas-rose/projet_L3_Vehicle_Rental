package projet.Simulation;
import java.util.Arrays;
import java.util.List;

/**
 * generate random names
 */
public class RandomNameGenerator {

    /**
     * default constructor
    */
    protected RandomNameGenerator(){};

    /**
     * a list of name
     */
    private static List<String> lst_name = Arrays.asList("Vladimir", "François", "Sylvain", "Stéphane", "Pierre", "Marie", "Miku", "Claire", "Obscur", "Lucie", "Charlotte", "Anne");
    /**
     * a list of surname 
     */
    private static List<String> lst_surname = Arrays.asList("Caby", "Lemaire", "Salvati" , "Mille", "Declayes", "Varré", "Frattini", "Mbappé", "Macron", "Poutine", "Hatsune");

    /**
     * generate a name composed by a name and a surname 
     * @return the name 
     */
    public static String generateName() {
        String name = RandomNameGenerator.lst_name.get((int)(Math.random()*RandomNameGenerator.lst_name.size()));
        String surname = RandomNameGenerator.lst_surname.get((int)(Math.random()*RandomNameGenerator.lst_surname.size()));
        return name + " " + surname;
    }
}
