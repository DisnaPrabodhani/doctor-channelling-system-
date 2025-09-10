import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class patient {
    private String id;
    private String name;
    private String mobile;

    public patient(String id, String name, String mobile) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getMobile() { return mobile; }

    @Override
    public String toString() {
        return "Patient{id='" + id + "', name='" + name + "', mobile='" + mobile + "'}";
    }
}

class doctor {
    private String id;
    private String name;
    private String specialization;
    private ArrayList<String> availableSlots;
    private double consultationFee;

    public doctor(String id, String name, String specialization, ArrayList<String> availableSlots, double consultationFee) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.availableSlots = availableSlots;
        this.consultationFee = consultationFee;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public ArrayList<String> getAvailableSlots() { return availableSlots; }
    public void addSlot(String slot) { availableSlots.add(slot); }

    @Override
    public String toString() {
        return "Doctor{id='" + id + "', name='" + name + "', specialization='" + specialization + "', availableSlots=" + availableSlots + "}";
    }
}

class appointment {
    private String id;
    private String patientId;
    private String doctorId;
    private String slot;
    private LocalDateTime bookingTime;

    public appointment(String id, String patientId, String doctorId, String slot) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.slot = slot;
        this.bookingTime = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public String getSlot() { return slot; }

    @Override
    public String toString() {
        return "Appointment{id='" + id + "', patientId='" + patientId + "', doctorId='" + doctorId + "', slot='" + slot + "', bookingTime=" + bookingTime + "}";
    }
}

public class AppointmentCancellation {
    private static Map<String, patient> patients = new HashMap<>();
    private static Map<String, doctor> doctors = new HashMap<>();
    private static Map<String, appointment> appointments = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    private static void initializeSampleData() {
        // Sample patients
        patients.put("P1001", new patient("P1001", "John Doe", "0712345678"));
        patients.put("P1002", new patient("P1002", "Jane Smith", "0723456789"));

        // Sample doctors
        ArrayList<String> slotsDisna = new ArrayList<>(List.of("9:00-10:00", "10:00-11:00"));
        doctors.put("D101", new doctor("D101", "Disna", "Cardiology", slotsDisna, 50.0));
        ArrayList<String> slotsDinithi = new ArrayList<>(List.of("11:00-12:00", "12:00-13:00"));
        doctors.put("D102", new doctor("D102", "Dinithi", "Neurology", slotsDinithi, 60.0));

        // Sample appointments
        appointments.put("A1001", new appointment("A1001", "P1001", "D101", "9:00-10:00"));
        doctors.get("D101").removeSlot("9:00-10:00");
        appointments.put("A1002", new appointment("A1002", "P1002", "D102", "11:00-12:00"));
        doctors.get("D102").removeSlot("11:00-12:00");
    }

    private static void cancelAppointment() {
        System.out.println("\nCurrent Appointments:");
        for (appointment appointment : appointments.values()) {
            System.out.println(appointment);
        }

        System.out.print("Enter Appointment ID to cancel: ");
        String appointmentId = scanner.nextLine();

        appointment appointment = appointments.get(appointmentId);
        if (appointment == null) {
            System.out.println("Appointment not found!");
            return;
        }

        patient patient = patients.get(appointment.getpatientId());
        doctor doctor = doctors.get(appointment.getdoctorId());
        if (patient == null || doctor == null) {
            System.out.println("Invalid appointment data!");
            return;
        }

        // Cancel the appointment and restore the slot
        appointments.remove(appointmentId);
        doctor.addSlot(appointment.getSlot());

        System.out.println("Appointment cancelled successfully!");
        System.out.println("Notification: Dear " + patient.getName() + ", your appointment with Dr. " + doctor.getName() + " at " + appointment.getSlot() + " has been cancelled.");
        System.out.println("Updated Appointment Details Removed: " + appointment);
    }

    public static void main(String[] args) {
        System.out.println("Appointment Cancellation System - " + LocalDateTime.now());
        initializeSampleData();

        // Cancel sample appointments
        cancelAppointment(); // Cancel Disna's appointment
        cancelAppointment(); // Cancel Dinithi's appointment

        // Display remaining appointments
        System.out.println("\nRemaining Appointments:");
        for (appointment appointment : appointments.values()) {
            System.out.println(appointment);
        }
    }
}