
/**
 * Represents a general employee within the HR system.
 * Calculates years of service and employee ID
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 11/21/2025
 */
public class Employee extends Person
{

    private int hireYear;
    private String idNum;
    /**
     * Defualt Constructor Creates a placeholder employee in onboarding status.
     */
    public Employee()
    {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }

    /**
     * Constructs an employee using a name,hire year and ID number.
     * 
     * @param name the employees full name
     * @param hireYear the year the employee was hired
     * @param idNum the employees ID number
     */
    public Employee(String name,int hireYear, String idNum)
    {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;

    }

    /**
     * Retrives the employees hire year.
     * @return the year hired
     */
    public int getHireYear()
    {
        return hireYear;
    }

    /**
     * Updates the hire year.
     * @param hireYear the new hire year to assign.
     */
    public void setHireYear(int hireYear)
    {
        this.hireYear = hireYear;
    }

    /**
     * Retrives the employees ID number
     * @return the employee ID
     */
    public String getIdNum()
    {
        return idNum;
    }

    /**
     * Updates the employees ID number
     * @param idNum the new ID number
     */
    public void setIdNum(String idNum)
    {
        this.idNum = idNum;
    }

    /**
     * Calculates the employees total years of service.
     * @return years of service based on current year
     */
    public int getServiceYears()
    {
        int years = CURRENT_YEAR - this.hireYear;
        return years;
    }

    /**
     * Compares this employee to another object
     * @param o the object to compare with
     * @return true if both objects are employee instances with matching ID numbers
     */
    @Override
    public boolean equals (Object o){
        boolean isEqual = false;
        if (o != null && getClass()==o.getClass()){
            Employee copy = (Employee)o;
            if (idNum.equalsIgnoreCase(copy.idNum))
                isEqual = true;
        }
        return isEqual;
    }

    /**
     * Returns a human readable summary of this employee
     * @return a formmated string containg name,ID, hire year and years of service
     */
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(getName()).append("\n");
        sb.append("ID Number: ").append(idNum).append("\n");
        sb.append("Year Hired: ").append(hireYear)
        .append(", Years Of Service: ").append(getServiceYears());
        return sb.toString();
    }
}