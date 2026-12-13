import java.io.IOException;
/**
 * RegDemo aims to test functionality of Citizen, CarOwner, and RegistrationMethods.
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 12/13/2026
 */
public class RegDemo {
    public static void main(String[] args) throws IOException {
        int size;

        // Get the input and output file locations from the user
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();

        // Load every car owner in the csv file into an array
        size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);

        // Owners whose registration is over 1 year old
        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        // Owners whose registration is 10 to 12 months old
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

        // Tell the user where to find the results
        System.out.println("The output file is located at: " + dmv.getOutputFileName());
    }
}
