import java.io.*;
import java.util.*;
/**
 * RegistrationMethods holds input and output file names as well as month and year of car registration.
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 12/13/2026
 */
public class RegistrationMethods {
    // The "current" date that registrations are compared against
    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    private String inputFileName;
    private String outputFileName;

    /**
     * setFileNames() prompts the user for a valid directory until a valid directory is given.
     */
    public void setFileNames() {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path of the registration csv file: ");
        inputFileName = keyboard.nextLine().trim();
        File inputFile = new File(inputFileName);

        while (!inputFile.isFile()) {
            System.out.print("File not found. Enter the path of the registration csv file: ");
            inputFileName = keyboard.nextLine().trim();
            inputFile = new File(inputFileName);
        }

        System.out.print("Enter the path for the output file: ");
        outputFileName = keyboard.nextLine().trim();
    }

    /**
     * getArraySize() decides how many lines are in the input file so we may initialize an appropriately sized variable.
     * 
     * @return  count is an int representing how many lines are present in the input file.
     */
    public int getArraySize() throws IOException {
        Scanner input = new Scanner(new File(inputFileName));
        int count = 0;

        input.nextLine(); // skip the header line
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (!line.trim().isEmpty()) {
                count++;
            }
        }

        input.close();
        return count;
    }

    /**
     * processTextToArray(CarOwner[]) takes the input file, parses the data, and adds a new CarOwner object to the array.
     * 
     * @param inArray is CarOwner object array which will be used to store new CarOwner objects.
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException {
        Scanner inputStream = new Scanner(new File(inputFileName));
        int element = 0;

        String input = inputStream.nextLine(); // skip the header line
        while (inputStream.hasNextLine()) {
            input = inputStream.nextLine();
            if (!input.trim().isEmpty()) {
                // Column order: last name, first name, license, month, year
                String[] parts = input.split(",");
                String last = parts[0].trim();
                String first = parts[1].trim();
                String license = parts[2].trim();
                int month = Integer.parseInt(parts[3].trim());
                int year = Integer.parseInt(parts[4].trim());

                inArray[element] = new CarOwner(first, last, license, month, year);
                element++;
            }
        }

        inputStream.close();
    }

    /**
     * printArrayToFile(String, CarOwner[]) does as implied, adding each CarOwner object to the file with a specified header.
     * 
     * @param  inMsg is a String object that will become the header for this array
     * @param  inArray is this/any array you would like to print to the file.
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException {
        // true = append, so each call adds to the file instead of replacing it
        PrintWriter output = new PrintWriter(new FileWriter(outputFileName, true));

        output.println(inMsg);
        for (int i = 0; i < inArray.length; i++) {
            output.println(inArray[i]);
        }
        output.println();

        output.close();
    }

    /**
     * flagOverdueOwners(CarOwner[]) calls the helper method getMonthsOld(CarOwner) to decide whose registration has expired, returning an array with this info.
     * 
     * 
     * @param  inArray is the array you want to assess.
     * 
     * @return  overdue is a CarOwner[] data type the holds all overdue registrations.
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        // count the matches
        int count = 0;
        for (int i = 0; i < inArray.length; i++) {
            if (getMonthsOld(inArray[i]) > 12) {
                count++;
            }
        }

        // fill an array of exactly that size
        CarOwner[] overdue = new CarOwner[count];
        int element = 0;
        for (int i = 0; i < inArray.length; i++) {
            if (getMonthsOld(inArray[i]) > 12) {
                overdue[element] = inArray[i];
                element++;
            }
        }
        return overdue;
    }

    /**
     * flagAlmostDueOwners(CarOwner[]) calls the helper method getMonthsOld(CarOwner) to pick out those whose registration is almost expired.
     * 
     * @param  inArray is the array you want to assess.
     * 
     * @return  almostDue is a CarOwner[] data type the holds close to overdue registrations.
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        //count the matches
        int count = 0;
        for (int i = 0; i < inArray.length; i++) {
            int monthsOld = getMonthsOld(inArray[i]);
            if (monthsOld >= 10 && monthsOld <= 12) {
                count++;
            }
        }

        //fill an array of exactly that size
        CarOwner[] almostDue = new CarOwner[count];
        int element = 0;
        for (int i = 0; i < inArray.length; i++) {
            int monthsOld = getMonthsOld(inArray[i]);
            if (monthsOld >= 10 && monthsOld <= 12) {
                almostDue[element] = inArray[i];
                element++;
            }
        }
        return almostDue;
    }
    
    /**
     * getOutputFileName() is a simple getter for the outputFileName variable.
     * 
     * @return outputFileName is the string representing where file should be placed.
     */
    public String getOutputFileName() {
        return outputFileName;
    }

    /**
     * helper method called by flagOverdueOwners(CarOwner[]) and flagAlmostDueOwners(CarOwner[]). This method finds how many months since the car owner last registered.
     * 
     * @param  owner is a CarOwner object representing whose data we are dealing with.
     */
    private int getMonthsOld(CarOwner owner) {
        return (REG_YEAR - owner.getYear()) * 12 + (REG_MONTH - owner.getMonth());
    }
}
