/**
 * Represents a generic person in the hospital system.
 */
public class Person {
    protected int personID;
    protected String name;
    protected int age;
    protected String gender;
    protected String address;
    protected String contactDetails;

    /**
     * Displays personal details.
     */
    public void viewPersonalDetails() {
        System.out.println(name + ", " + age + ", " + gender);
    }
}
