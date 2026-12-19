/**
 * CarOwner is a Citizen who owns a vehicle. In addition to a name, a car owner
 * has a license plate and the month and year the registration was last renewed.
 * 
 * @author Luis Castillo
 * @since 12/17/2026
 * @version V1.0
 */
public class CarOwner extends Citizen
{
    /** The license plate, such as "ABC-123". */
    private String license;

    /** The month (1-12) of the registration. */
    private int month;

    /** The year of the registration. */
    private int year;

    /**
     * No-arg constructor. Sets the first and last name to "No Name",
     * the license to "Not Assigned", and the month and year to 0.
     */
    public CarOwner()
    {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Constructor that sets all of the car owner's data to the values passed in.
     *
     * @param inFirst   the owner's first name
     * @param inLast    the owner's last name
     * @param inLicense the license plate
     * @param inMonth   the registration month
     * @param inYear    the registration year
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear)
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets the license plate.
     *
     * @param inLicense the new license plate
     */
    public void setLicense(String inLicense)
    {
        license = inLicense;
    }

    /**
     * Gets the license plate.
     *
     * @return the license plate
     */
    public String getLicense()
    {
        return license;
    }

    /**
     * Sets the registration month.
     *
     * @param inMonth the new registration month
     */
    public void setMonth(int inMonth)
    {
        month = inMonth;
    }

    /**
     * Gets the registration month.
     *
     * @return the registration month
     */
    public int getMonth()
    {
        return month;
    }

    /**
     * Sets the registration year.
     *
     * @param inYear the new registration year
     */
    public void setYear(int inYear)
    {
        year = inYear;
    }

    /**
     * Gets the registration year.
     *
     * @return the registration year
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Returns the owner's full name, license, and registration month/year,
     * separated by tabs so the columns line up when printed.
     *
     * @return the car owner's data as a String
     */
    @Override
    public String toString()
    {
        return super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
    }
}