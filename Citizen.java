/**
 * Citizen represents a person living in the State of Looney Tunes,
 * Country of Warner Brothers. A citizen has a first name and a last name.
 *
 * @author Luis Castillo
 * @since 12/17/2026
 * @version V1.0
 */
public class Citizen
{
    /** The citizen's first name. */
    private String firstName;

    /** The citizen's last name. */
    private String lastName;

    /**
     * No-arg constructor. Sets both the first and last name to "No Name".
     */
    public Citizen()
    {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Constructor that sets the first and last name to the values passed in.
     *
     * @param inFirst the citizen's first name
     * @param inLast  the citizen's last name
     */
    public Citizen(String inFirst, String inLast)
    {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets the citizen's first name.
     *
     * @param inFirst the new first name
     */
    public void setFirstName(String inFirst)
    {
        firstName = inFirst;
    }

    /**
     * Gets the citizen's first name.
     *
     * @return the first name
     */
    public String getFirstName()
    {
        return firstName;
    }

    /**
     * Sets the citizen's last name.
     *
     * @param inLast the new last name
     */
    public void setLastName(String inLast)
    {
        lastName = inLast;
    }

    /**
     * Gets the citizen's last name.
     *
     * @return the last name
     */
    public String getLastName()
    {
        return lastName;
    }

    /**
     * Returns the citizen's full name: first name, a space, then last name.
     *
     * @return the full name as a String
     */
    @Override
    public String toString()
    {
        return firstName + " " + lastName;
    }
}