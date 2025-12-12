/**
 *  This class is a subclass of Citizen() and defines a car owner
 *  object.
 *  
 *  @author Dillon Roberto, droberto@student.sdccd.edu
 *  @version 1.0
 *  @since 08/12/2025
 */
public class CarOwner extends Citizen {
    private int month, year;
    private String license;
    
    /**
     *  No-arg constructor default for CarOwner that calls Citizen()
     */
    public CarOwner() {
        super();
        month = 0;
        year = 0;
        license = "No license";
    }
    
    /**
     *  Constructor that assigns a first name, last name, license
     *  info, and the month/year of registration for a car owner.
     *  
     *  @param inFirst is input first name to update.
     *  @param inLast is input last name to update.
     *  @param inLicense is input license info to update.
     *  @param inMonth is month of registration.
     *  @param inYear is year of registration.
     */
    public CarOwner(String inFirst, String inLast, String inLicense,
                    int inMonth, int inYear) {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }
    
    /**
     *  Method that will input the license information for the car
     *  owner.
     *  
     *  @param inLicense is input license info to update.
     */
    public void setLicense(String inLicense) {
        license = inLicense;
    }
    
    /**
     *  Method that takes the license information returns it.
     *  
     *  @return license info is output.
     */
    public String getLicense() {
        return license;
    }
    
    /**
     *  Method that inputs the registration month.
     *  
     *  @param inMonth is input month.
     */
    public void setMonth(int inMonth) {
        month = inMonth;
    }
    
    /**
     *  Method that takes registration month and returns it.
     *  
     *  @return month is output.
     */
    public int getMonth() {
        return month;
    }
    
    /**
     *  Method that inputs the registration year.
     *  
     *  @param inYear is input year.
     */
    public void setYear(int inYear) {
        year = inYear;
    }
    
    /**
     *  Method that takes registration year and returns it.
     *  
     *  @return year is output.
     */
    public int getYear() {
        return year;
    }
    
    /**
     *  A method that formats an output string with all info for
     *  a car owner, inheriting the name format from Citizen().
     *  
     *  @return formatted output string.
     */
    @Override
    public String toString() {
        return super.toString() + "\t\t" + license + "\t\t" + 
               month + "/" + year;
    }
}
