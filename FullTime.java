
/**
 * Represents a full time employee with an annual salary
 * Provides salary formmatting suitable for payroll output
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 11/21/2025
 */
public class FullTime extends Employee
{

    private double salary;

    /**
     * Default Constructor 
     * Creates a fulltime employee with 0 salary
     */
    public FullTime()
    {
        super();
        salary = 0.0;
    }

    /**
     *  Constructs a FullTime employee with complete initialization.
     *
     * @param name the employee's full name
     * @param hireYear the year the employee was hired
     * @param idNum the employee’s ID number
     * @param salary the annual salary
     */
    public FullTime(String name,int hireYear,String idNum,double salary)
    {
        super(name,hireYear,idNum);
        this.salary = salary;
    }

    /**
     * Sets the annual salary
     * @param salary the new salary value
     */
    public void setSalary(double salary)
    {
        this.salary = salary;
    }

    /**
     * Retrives the current salary
     * @return the annual salary
     */
    public double getSalary()
    {
        return this.salary;
    }

    /**
     * Returns a formmated employee summary including salary
     * @return string containing employee details and salary
     */
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append(System.lineSeparator());
        sb.append("Salary: ");
        String formattedSalary = String.format("$%,.2f" , salary);
        sb.append(formattedSalary);
        return sb.toString();

    }
}