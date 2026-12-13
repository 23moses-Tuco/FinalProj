
/**
 * The most generic class of the final lab, the Citzen class holds information like name, which can exist without being a car owner.
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 12/13/2026
 */
public class Citizen {
    private String firstName;
    private String lastName;

    /**
     * Citizen() is a simlpe no-arg constructor initializing no name to both first and last
     * of a no-arg Citizen object.
     */
    public Citizen() {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Citizen(String, String) aims to create a new object while initializing first and last
     * name, respectively.
     * 
     * @param  inFirst is a String object representing first name
     * @param  inLast is a String object representing last name
     */
    public Citizen(String inFirst, String inLast) {
        firstName = inFirst;
        lastName = inLast;
    }
    
    /**
     * setFirstName is a simple setter for first name variable.
     * 
     * @param  inFirst is a String object representing first name sub
     */
    public void setFirstName(String inFirst) {
        firstName = inFirst;
    }
    
    /**
     * getFirstName() is a simple getter for the first name variable.
     */
    public String getFirstName() {
        return firstName;
    }
    
    /**
     * setLastName is a simple setter for last name variable.
     * 
     * @param  inLast is a String object representing last name sub.
     */
    public void setLastName(String inLast) {
        lastName = inLast;
    }
    
    /**
     * getlastName() is a simple getter for the last name variable.
     */
    public String getLastName() {
        return lastName;
    }
    
    /**
     * toString returns first and last name of a Citizen.
     */
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
