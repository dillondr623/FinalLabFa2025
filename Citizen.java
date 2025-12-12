/**
 *  This class is a superclass that defines a citizen object
 *  
 *  @author Dillon Roberto, droberto@student.sdccd.edu
 *  @version 1.0
 *  @since 08/12/2025
 */
public class Citizen {
    private String firstName;
    private String lastName;
    
    /**
     *  No-arg constructor default for citizen with no name.
     */
    public Citizen() {
        firstName = "No Name";
        lastName = "No Name";
    }
    
    /**
     *  Constructor that assigns a first and last name for a
     *  citizen.
     *  
     *  @param inFirst is the input first name to update.
     *  @param inLast is the input last name to update.
     */
    public Citizen(String inFirst, String inLast) {
        firstName = inFirst;
        lastName = inLast;
    }
    
    /**
     *  Method that assigns a first name for a citizen.
     *  
     *  @param inFirst is input first name to update.
     */
    public void setFirstName(String inFirst) {
        firstName = inFirst;
    }
    
    /**
     *  Method that takes the first name and returns it.
     *  
     *  @return first name of citizen that is output.
     */
    public String getFirstName() {
        return firstName;
    }
    
    /**
     *  Method that assigns a last name for a citizen.
     *  
     *  @param inLast is input last name to update.
     */
    public void setLastName(String inLast) {
        lastName = inLast;
    }
    
    /**
     *  Method that takes the last name and returns it
     *  
     *  @return last name of citizen that is output.
     */
    public String getLastName() {
        return lastName;
    }
    
    /**
     *  Method that outputs a string, printing the first and last
     *  name.
     *  
     *  @return formatted output.
     */
    public String toString() {
        return firstName + " " + lastName;
    }
}