
/**
 * CarOwner is subclass of the class Citizen which holds information like license, month and year.
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 12/13/2026
 */
public class CarOwner extends Citizen {
    private String license;
    private int month;
    private int year;

    /**
     * CarOwner() is a no-arg constructor for CarOwner() objects.
     */
    public CarOwner() {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * CarOwner(String, String, String, int, int) creates a new CarOwner object with
     * specified attributes.
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear) {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * setLicense(String) is a simple setter for the License variable.
     */
    public void setLicense(String inLicense) {
        license = inLicense;
    }
    
    /**
     * getLicense() is a simple getter for the license variable.
     */
    public String getLicense() {
        return license;
    }

    /**
     * setMonth(int) is a simple setter for the month variable.
     */
    public void setMonth(int inMonth) {
        month = inMonth;
    }

    /**
     * getMonth() is a simple getter for the month variable.
     */
    public int getMonth() {
        return month;
    }

    /**
     * setYear(int) is a simple setter for the year variable.
     */
    public void setYear(int inYear) {
        year = inYear;
    }

    /**
     * getYear() is a simple getter for the year variable.
     */
    public int getYear() {
        return year;
    }

    /**
     * toString() prints out the first and last names, license, month and year.
     */
    @Override
    public String toString() {
        return super.toString() + ", License: " + license + ", Registered: " + month + "/" + year;
    }
}
