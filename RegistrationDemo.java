/**
 * RegistrationDemo is the driver for the license registration tracking system
 * for the State of Looney Tunes. It reads registration.csv, then writes the list
 * of all car owners, the owners with an expired registration, and the owners whose
 * registration expires in three months or less to an output file.
 * 
 * @author Luis Castillo
 * @since 12/17/2026
 * @version V1.0
 */
import java.io.*;

public class RegistrationDemo
{
    /**
     * Runs the registration tracking system.
     *
     * @param args not used
     * @throws IOException if a file cannot be read or written
     */
    public static void main(String[] args) throws IOException
    {
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();

        int size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);

        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

        String outputPath = dmv.getOutputFileName();
        System.out.println("The output file can be found at: " + outputPath);
    }
}