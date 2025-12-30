/**
 * Represents an appointment.
 */
public class Appoinment {
    private int appoinmentID;
    private String appoinmentDate;
    private String appoinmentTime;

    public void rescheduleAppointment() {
        System.out.println("Appointment rescheduled.");
    }

    public void cancelAppointment() {
        System.out.println("Appointment cancelled.");
    }

    public void viewAppointmentDetails() {
        System.out.println("Viewing appointment details.");
    }
}
