
/**
 * Provides basic name handling and serves as the parent class.
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 11/21/2025
 */
public class Person
{
    private String name;
    public final static int CURRENT_YEAR = 2025;

    /**
     * Creates a person with a placeholder name.
     */
    public Person()
    {
        name = "No Name Yet";
    }

    /**
     * Constructs a person with a specified name.
     * @param name the full name of the person
     */
    public Person(String name)
    {
        this.name = name;
    }

    /**
     * Updates the persons name.
     * @param name the new to assign
     */
    public void setName(String name)
    {
        this.name = name;
    }

    /**
     * Retrieves the persons name.
     * @return the persons name
     */
    public String getName()
    {
        return name;
    }

    /**
     * Returns a string representation of the person.
     * @return the name formated to :"Name: <name>"
     * 
     */
    @Override
    public String toString()
    {
        return "Name: " + name;
    }
}