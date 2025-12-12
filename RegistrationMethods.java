import java.util.Arrays;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
/**
 *  This class contains methods necessary to put use to actualized
 *  CarOwner objects. This includes obtaining input information,
 *  organinzing it, calculating when registration is within 3 months
 *  of being over due, and when it is over due, and finally writing
 *  all of this information to an output file for convinient storage.
 *  
 *  @author Dillon Roberto, droberto@student.sdccd.edu
 *  @version 1.0
 *  @since 08/12/2025
 */
public class RegistrationMethods {
    private String inputFileName, outputFileName;
    private static final int REG_MONTH = 4;
    private static final int REG_YEAR = 2025;
    
    /**
     *  This method retrieves the input file when the user enters
     *  the file path and verifies it valid. Then prompts the user
     *  to disclose the path where the output file should be placed.
     */
    public void setFileNames() throws IOException {
        String filePath;
        
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the path to the registrations.csv" +
                         "file (ie c:/tmp/registration.csv): ");

        filePath = input.nextLine();
        File inFile = new File(filePath);

        while (!inFile.exists()) {
            System.out.print("File not found. Please re-enter the " +
                             "path to the registrations.csv file: ");
            filePath = input.nextLine();
            inFile = new File(filePath);
        }

        inputFileName = filePath;

        System.out.print("Enter the path where output.txt should" +
                         "be saved (ie c:/tmp/output.txt): ");
        outputFileName = input.nextLine();
    }

    /**
     *  This method will be used to determine the size of the array
     *  needed based on the number of lines that are in the input
     *  text.
     *  
     *  @return numOfLines is total number of lines returned.
     */
    public int getArraySize() throws IOException {
        int numOfLines = 0;
        
        File inFile = new File(inputFileName);
        
        Scanner input = new Scanner(inFile);

        if (input.hasNextLine()) {
            input.nextLine();
        }

        while (input.hasNextLine()) {
            input.nextLine();
            numOfLines++;
        }
        input.close();
        return numOfLines;
    }
    
    /**
     *  For all of the lines of the input file, a CarOwner object
     *  will be added to the inArray.
     *  
     *  @param inArray is the array to be created with CarOwner
     *  objects.
     */
    public void processTextToArray(CarOwner[] inArray) throws
                                   IOException {
        int index = 0;
        String input;
                                       
        File inFile = new File(inputFileName);
        Scanner fileInput = new Scanner(inFile);

        input = fileInput.nextLine();

        while (fileInput.hasNextLine()) {
            String inputLine, firstName, lastName, licenseNum;
            int monthIn, yearIn;
            
            inputLine = fileInput.nextLine();
            String[] element = inputLine.split(",");

            lastName = element[0];
            firstName = element[1];
            licenseNum = element[2];
            monthIn = Integer.parseInt(element[3]);
            yearIn = Integer.parseInt(element[4]);

            //Create a CarOwner object
            CarOwner car = new CarOwner(firstName, lastName,
                             licenseNum, monthIn, yearIn);
            inArray[index] = car;
            
            index++;
        }
        fileInput.close();
    }

    /**
     *  This method writes a list of CarOwner objects to the output
     *  file.
     *  
     *  @param inMsg is the message printed before array.
     *  @param inArray is the array to be written to output file.
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray)
                                 throws IOException {
        FileWriter writer = new FileWriter(outputFileName, true);
        PrintWriter printer = new PrintWriter(writer);
        printer.println(inMsg);

        for (CarOwner car : inArray) {
            printer.println(car);
        }

        printer.println();
        printer.close();
    }

    /**
     *  This method will build and return an array of almost due
     *  cars that are set to expire within 3 months.
     *  
     *  @param inArray is array being evaluated
     *  @return almostDueNotice is an array with cars almost due.
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        int monthsTotal = (REG_YEAR * 12) + REG_MONTH;
    
        //first pass to create array size
        int counter1 = 0;
        for (CarOwner car : inArray) {
            if (car != null) {
                int carMonths = car.getYear() * 12 + car.getMonth();
                int diff = monthsTotal - carMonths;
                if (diff > 9 && diff <= 12) {
                    counter1++;
                }
            }
        }
    
        //second pass to fill created array
        CarOwner[] almostDueNotice = new CarOwner[counter1];
        int counter2 = 0;
        for (CarOwner car : inArray) {
            if (car != null) {
                int carMonths = car.getYear() * 12 + car.getMonth();
                int diff = monthsTotal - carMonths;
                if (diff > 9 && diff <= 12) {
                    almostDueNotice[counter2] = car;
                    counter2++;
                }
            }
        }
        return almostDueNotice;
    }
    
    /**
     *  This method will build and return an array of over due
     *  cars that are already expired.
     *  
     *  @param inArray is the array being evaluated.
     *  @return overDueNotice is array returned with expired cars.
     */
    public CarOwner[] flagOverDueOwners(CarOwner[] inArray) {
        int monthsTotal = (REG_YEAR * 12) + REG_MONTH;
    
        //first pass to create array size
        int counter1 = 0;
        for (CarOwner car : inArray) {
            if (car != null) {
                int carMonths = car.getYear() * 12 + car.getMonth();
                int diff = monthsTotal - carMonths;
    
                if (diff > 12) {
                    counter1++;
                }
            }
        }
    
        //second pass to fill created array
        CarOwner[] overDueNotice = new CarOwner[counter1];
        int counter2 = 0;
        for (CarOwner car : inArray) {
            if (car != null) {
                int carMonths = car.getYear() * 12 + car.getMonth();
                int diff = monthsTotal - carMonths;
    
                if (diff > 12) {
                    overDueNotice[counter2] = car;
                    counter2++;
                }
            }
        }
        return overDueNotice;
    }

    /**
     *  This method returns the file path of the output.txt file
     *  that is written with the various car registration info.
     *  
     *  @return outputFileName is the output.txt file path returned.
     */
    public String getOutputFileName() {
        return outputFileName;
    }
}