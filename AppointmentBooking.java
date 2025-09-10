import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Patient {
    private String id;
    private String name;
    private String mobile;

    public Patient(String id, String name, String mobile) {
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

class Doctor {
    private String id;
    private String name;
    private String specialization;
    private ArrayList<String> availableSlots;
    private double consultationFee;

    public Doctor(String id, String name, String specialization, ArrayList<String> availableSlots, double consultationFee) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.availableSlots = availableSlots;
        this.consultationFee = consultationFee;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public ArrayList<String> getAvailableSlots() { return availableSlots; }
    public void removeSlot(String slot) { availableSlots.remove(slot); }

    @Override
    public String toString() {
        return "Doctor{id='" + id + "', name='" + name + "', specialization='" + specialization + "', availableSlots=" + availableSlots + "}";
    }
}

class Appointment {
    private String id;
    private String patientId;
    private String doctorId;
    private String slot;
    private LocalDateTime bookingTime;

    public Appointment(String id, String patientId, String doctorId, String slot) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.slot = slot;
        this.bookingTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Appointment{id='" + id + "', patientId='" + patientId + "', doctorId='" + doctorId + "', slot='" + slot + "', bookingTime=" + bookingTime + "}";
    }
}

public class AppointmentBooking {
    private static Map<String, Patient> patients = new HashMap<>();
    private static Map<String, Doctor> doctors = new HashMap<>();
    private static Map<String, Appointment> appointments = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    private static void initializeSampleData() {
        // Sample patients
        patients.put("P1001", new Patient("P1001", "John Doe", "0712345678"));
        patients.put("P1002", new Patient("P1002", "Jane Smith", "0723456789"));

        // Sample doctors
        ArrayList<String> slotsDisna = new ArrayList<>(List.of("9:00-10:00", "10:00-11:00"));
        doctors.put("D101", new Doctor("D101", "Disna", "Cardiology", slotsDisna, 50.0));
        ArrayList<String> slotsDinithi = new ArrayList<>(List.of("11:00-12:00", "12:00-13:00"));
        doctors.put("D102", new Doctor("D102", "Dinithi", "Neurology", slotsDinithi, 60.0));
    }

    private static void bookAppointment() {
        System.out.println("\nAvailable Doctors:");
        for (Doctor doctor : doctors.values()) {
            System.out.println(doctor);
        }

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();
        System.out.print("Enter Doctor ID: ");
        String doctorId = scanner.nextLine();
        System.out.print("Enter Preferred Slot (e.g., 9:00-10:00): ");
        String slot = scanner.nextLine();

        Patient patient = patients.get(patientId);
        Doctor doctor = doctors.get(doctorId);

        if (patient == null) {
            System.out.println("Patient not found!");
            return;
        }
        if (doctor == null) {
            System.out.println("Doctor not found!");
            return;
        }
        if (!doctor.getAvailableSlots().contains(slot)) {
            System.out.println("Slot not available for this doctor!");
            return;
        }

        String appointmentId = "A" + (appointments.size() + 1001);
        Appointment appointment = new Appointment(appointmentId, patientId, doctorId, slot);
        appointments.put(appointmentId, appointment);
        doctor.removeSlot(slot);

        System.out.println("Appointment booked successfully!");
        System.out.println("Notification: Dear " + patient.getName() + ", your appointment with Dr. " + doctor.getName() + " at " + slot + " is confirmed.");
        System.out.println("Appointment Details: " + appointment);
    }

    public static void main(String[] args) {
        System.out.println("Appointment Booking System - " + LocalDateTime.now());
        initializeSampleData();

        // Book sample appointments
        bookAppointment(); // Book for Disna
        bookAppointment(); // Book for Dinithi

        // Display all appointments
        System.out.println("\nAll Booked Appointments:");
        for (Appointment appointment : appointments.values()) {
            System.out.println(appointment);
        }
    }
}