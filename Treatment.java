/**
 * Represents a treatment or medication.
 */
public class Treatment {
    private int treatmentID;
    private String type;
    private String description;

    public void updateDescription() {
        System.out.println("Description updated.");
    }

    public void viewTreatmentDetails() {
        System.out.println("Viewing treatment details.");
    }
}
