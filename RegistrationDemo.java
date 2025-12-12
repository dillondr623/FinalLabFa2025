import java.io.IOException;
/**
 *  This application, in conjuction with RegistrationMethods, will
 *  construct CarOwner objects (a subclass of Citizen), for use by
 *  the Looney Tune State DMV. This organization is the responsible
 *  agency for keeping license information for each car up to date.
 *  They will alert the registered name to the car when they are 
 *  within 3 months of being over due, as well as notify when the 
 *  vehicle license is over due.
 *
 *  @author Dillon Roberto, droberto@student.sdccd.edu
 *  @version 1.0
 *  @since 08/12/2025
 */
public class RegistrationDemo {
    public static void main(String[] args) throws IOException {
        RegistrationMethods dmv = new RegistrationMethods();

        dmv.setFileNames();

        int size = dmv.getArraySize();

        CarOwner[] ltState = new CarOwner[size];

        dmv.processTextToArray(ltState);

        dmv.printArrayToFile("List of Car Owners", ltState);

        CarOwner[] overdue = dmv.flagOverDueOwners(ltState);

        dmv.printArrayToFile("Owners with Expired Registration",
                             overdue);

        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);

        dmv.printArrayToFile("Owners with registration expiring " +
                             "in three months or less", almostDue);

        System.out.println("The output file can be found at: " + 
                           dmv.getOutputFileName());
    }
}