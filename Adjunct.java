
/**
 * Represents an adjunct employee paid hourly
 * Stores worked hours and hourly pay rate and calculates total salary
 *
 * @author Alek Robles Ibarra
 * @version 11/21/2025
 */
public class Adjunct extends Employee
{
    private double hours;
    private double hrRate;

    /**
     * Default Constructor 
     * Creates an adjunct with zero hours and rate.
     */
    public Adjunct()
    {
        super();
        hours = 0;
        hrRate = 0;
    }

    /**
     * Constructs a fully initialized adjunct employee
     * @param name the employee's name
     * @param hireYear the year of hire
     * @param idNum the ID number
     * @param hours total hours worked
     * @param hrRate hourly pay rate
     */
    public Adjunct(String name,int hireYear,String idNum,double hours,double hrRate)
    {
        super(name,hireYear,idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /**
     * Retrieves hours worked.
     * @return the number of hours
     */
    public double getHours()
    {
        return hours;
    }

    /**
     * Updates hours worked.
     * @param hours new hours value
     */
    public void setHours(double hours)
    {
        this.hours = hours;
    }

    /**
     * Retrieves the hourly pay rate
     * @return hourly rate
     */
    public double getHrRate()
    {
        return hrRate;
    }

    /**
     * Updates the hourly rate
     * @param hrRate new pay rate
     */
    public void setHrRate(double hrRate)
    {
        this.hrRate = hrRate;
    }

    /**
     * Computes adjunct salary based on hours and rate
     * @param hours hours worked
     * @param hrRate hourly rate
     * @return total pay (hours × rate)
     */
    public double getSalary(double hours,double hrRate)
    {
        double result = hours * hrRate;
        return result;
    }

    /**
     * Returns a formatted summary of adjunct pay and employee details.
     * @return multiline string describing employee and compensation
     */
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(getName()).append("\n");
        sb.append("ID Number: ").append(getIdNum()).append("\n");
        sb.append("Year Hired: ").append(getHireYear())
        .append(", Years Of Service: ").append(getServiceYears()).append("\n");

        double salary = hours * hrRate;

        sb.append("Hours: ").append(hours)
        .append(", Hourly Rate: ").append(hrRate)
        .append(", Salary: ").append(String.format("$%,.2f", salary));

        return sb.toString();

    }
}