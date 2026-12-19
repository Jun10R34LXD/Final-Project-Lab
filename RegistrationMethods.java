/**
 * RegistrationMethods holds the methods that read the registration csv file,
 * build an array of CarOwner objects, flag owners whose registration is expired
 * or about to expire, and write the results to an output file.
 * 
 * @author Luis Castillo
 * @since 12/17/2026
 * @version V1.0
 */
import java.io.*;
import java.util.Arrays;
import java.util.Scanner;
public class RegistrationMethods
{
    /** Path of the csv file to process. */
    private String inputFileName;

    /** Path of the file the results are written to. */
    private String outputFileName;

    /** The current month used to judge registrations. */
    private static final int REG_MONTH = 4;

    /** The current year used to judge registrations. */
    private static final int REG_YEAR = 2026;

    /**
     * Prompts the user for the path of the csv file, holding the user until a file
     * that exists is entered, then prompts for the path of the output file.
     * An existing output file is emptied so each run starts with a clean file.
     *
     * @throws IOException if the output file cannot be created
     */
    public void setFileNames() throws IOException
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
        String path = keyboard.nextLine();
        File inFile = new File(path);
        while (!inFile.exists())
        {
            System.out.print("File not found. Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
            path = keyboard.nextLine();
            inFile = new File(path);
        }
        inputFileName = path;

        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine();

        // printArrayToFile appends, so start each run with an empty file
        new FileWriter(outputFileName).close();
    }

    /**
     * Counts the lines of data in the input file, not counting the header line.
     *
     * @return the number of data lines in the input file
     * @throws IOException if the input file cannot be read
     */
    public int getArraySize() throws IOException
    {
        File inFile = new File(inputFileName);
        Scanner input = new Scanner(inFile);
        int count = 0;

        input.nextLine();   // skip the header line
        while (input.hasNextLine())
        {
            String line = input.nextLine();
            if (!line.trim().isEmpty())
            {
                count++;
            }
        }
        input.close();
        return count;
    }

    /**
     * Reads each line of the csv file and stores a new CarOwner for it in the array
     * passed in. The csv columns are last, first, license, month, year.
     *
     * @param inArray the array to fill with CarOwner objects
     * @throws IOException if the input file cannot be read
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException
    {
        File inFile = new File(inputFileName);
        Scanner inputStream = new Scanner(inFile);
        int element = 0;

        String input = inputStream.nextLine();   // skip the header line
        while (inputStream.hasNextLine() && element < inArray.length)
        {
            input = inputStream.nextLine();
            if (!input.trim().isEmpty())
            {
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
     * Appends a message followed by every element of the array to the output file,
     * one per line, then a blank line.
     *
     * @param inMsg   the header message to print first
     * @param inArray the array of car owners to print
     * @throws IOException if the output file cannot be written
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException
    {
        FileWriter fw = new FileWriter(outputFileName, true);
        PrintWriter output = new PrintWriter(fw);

        output.println(inMsg);
        for (int i = 0; i < inArray.length; i++)
        {
            output.println(inArray[i]);
        }
        output.println();
        output.close();
    }

    /**
     * Calculates how many months old a registration is, based on the current
     * REG_MONTH and REG_YEAR.
     *
     * @param inOwner the car owner whose registration is checked
     * @return the age of the registration in months
     */
    private int getMonthsOld(CarOwner inOwner)
    {
        return (REG_YEAR - inOwner.getYear()) * 12 + (REG_MONTH - inOwner.getMonth());
    }

    /**
     * Creates an array of the owners whose registration has expired, meaning it
     * is over 12 months old.
     *
     * @param inArray the array of all car owners
     * @return a new array holding only the owners with an expired registration
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
    {
        int count = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            if (getMonthsOld(inArray[i]) > 12)
            {
                count++;
            }
        }

        CarOwner[] overdue = new CarOwner[count];
        int element = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            if (getMonthsOld(inArray[i]) > 12)
            {
                overdue[element] = inArray[i];
                element++;
            }
        }
        return overdue;
    }

    /**
     * Creates an array of the owners whose registration expires in three months
     * or less, meaning it is 10 to 12 months old.
     *
     * @param inArray the array of all car owners
     * @return a new array holding only the owners whose registration is almost due
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
    {
        int count = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            int age = getMonthsOld(inArray[i]);
            if (age >= 10 && age <= 12)
            {
                count++;
            }
        }

        CarOwner[] almostDue = new CarOwner[count];
        int element = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            int age = getMonthsOld(inArray[i]);
            if (age >= 10 && age <= 12)
            {
                almostDue[element] = inArray[i];
                element++;
            }
        }
        return almostDue;
    }

    /**
     * Gets the path of the output file so the user knows where to find it.
     *
     * @return the output file path
     */
    public String getOutputFileName()
    {
        return outputFileName;
    }
}