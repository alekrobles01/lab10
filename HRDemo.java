
/**
 * Demonstrates the employee, fulltime,and adjunct classes.
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 11/21/2025
 */
public class HRDemo
{
    public static void main(String[] args) {
        FullTime fred;
        Adjunct barney;
        FullTime wilma;
        Employee betty;
        FullTime wilma2;
        Person[] staff;
        Person[] staff2;
        int index = 1;

        fred = new FullTime("Flintstone, Fred" ,2013, "BR-1", 75000.1234);

        barney = new Adjunct("Rubble, Barney", 2014,"BR-2", 320, 60.55);

        wilma = new FullTime();

        wilma.setName("Flintstone, Wilma");
        wilma.setIdNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);

        betty = new Employee("Rubble, Betty",2020,"BR-4");

        wilma2 = new FullTime("Slate, Wilma", 2016 , "BR-3", 78123.2468);

        Person[] staffArray = {fred,barney,wilma,betty,wilma2};
        staff = staffArray;

        index = 1;
        for(Person p : staff) {
            System.out.println("Employee" + index);
            System.out.println(p);
            System.out.println();
            index++;

        }

        boolean areEqual = wilma.equals(wilma2);
        System.out.println("wilma and wilma2 are the same person: " + areEqual);
        System.out.println();


        wilma.setName("Slate, Wilma");

        Person[] staff2Array = {fred, barney, wilma, betty};
        staff2 = staff2Array;

        index = 1;

        for (Person p : staff2) {
            System.out.println("Employee" + index);
            System.out.println(p);
            System.out.println();
            index++;
        }
    }
}