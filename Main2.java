public class Main2 {
    public static void main(String[] args) {
        // Book some appointments
        AppointmentQueue appointments = new AppointmentQueue(3); // Only 3 slots available

        appointments.bookAppointment("Disna");
        appointments.bookAppointment("Dinithi");
        appointments.bookAppointment("Dilini");
        appointments.bookAppointment("Dinusha"); // Should indicate full

        // View next patient
        System.out.println("Next patient: " + appointments.nextPatient());

        // Cancel appointments
        appointments.cancelAppointment();
        appointments.cancelAppointment();
        appointments.cancelAppointment(); // Should indicate empty
    }
}