import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
    public void addSlot(String slot) { availableSlots.add(slot); }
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

    public String getId() { return id; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public String getSlot() { return slot; }
    public void setSlot(String slot) { this.slot = slot; }

    @Override
    public String toString() {
        return "Appointment{id='" + id + "', patientId='" + patientId + "', doctorId='" + doctorId + "', slot='" + slot + "', bookingTime=" + bookingTime + "}";
    }
}

public class AppointmentReschedule {
    private static Map<String, Patient> patients = new HashMap<>();
    private static Map<String, Doctor> doctors = new HashMap<>();
    private static Map<String, Appointment> appointments = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    private static void initializeSampleData() {
        // Sample patients
        patients.put("P1001", new Patient("P1001", "John Doe", "0712345678"));
        patients.put("P1002", new Patient("P1002", "Jane Smith", "0723456789"));

        // Sample doctors
        ArrayList<String> slotsDisna = new ArrayList<>(List.of("10:00-11:00", "11:00-12:00"));
        doctors.put("D101", new Doctor("D101", "Disna", "Cardiology", slotsDisna, 50.0));
        ArrayList<String> slotsDinithi = new ArrayList<>(List.of("12:00-13:00", "13:00-14:00"));
        doctors.put("D102", new Doctor("D102", "Dinithi", "Neurology", slotsDinithi, 60.0));

        // Sample appointments
        appointments.put("A1001", new Appointment("A1001", "P1001", "D101", "9:00-10:00"));
        doctors.get("D101").removeSlot("9:00-10:00");
        appointments.put("A1002", new Appointment("A1002", "P1002", "D102", "11:00-12:00"));
        doctors.get("D102").removeSlot("11:00-12:00");
    }

    private static void rescheduleAppointment() {
        System.out.println("\nCurrent Appointments:");
        for (Appointment appointment : appointments.values()) {
            System.out.println(appointment);
        }

        System.out.print("Enter Appointment ID to reschedule: ");
        String appointmentId = scanner.nextLine().trim();

        Appointment appointment = appointments.get(appointmentId);
        if (appointment == null) {
            System.out.println("Appointment not found!");
            return;
        }

        Patient patient = patients.get(appointment.getPatientId());
        Doctor doctor = doctors.get(appointment.getDoctorId());
        if (patient == null || doctor == null) {
            System.out.println("Invalid appointment data!");
            return;
        }

        System.out.println("Available Slots for Dr. " + doctor.getName() + ": " + doctor.getAvailableSlots());
        System.out.print("Enter new preferred slot (e.g., 10:00-11:00): ");
        String newSlot = scanner.nextLine().trim();

        if (newSlot.isEmpty() || !doctor.getAvailableSlots().contains(newSlot)) {
            System.out.println("Slot not available or invalid!");
            return;
        }

        // Reschedule the appointment
        doctor.addSlot(appointment.getSlot()); // Restore old slot
        doctor.removeSlot(newSlot); // Remove new slot
        appointment.setSlot(newSlot);

        System.out.println("Appointment rescheduled successfully!");
        System.out.println("Notification: Dear " + patient.getName() + ", your appointment with Dr. " + doctor.getName() + " has been rescheduled from " + appointment.getSlot() + " to " + newSlot + ".");
        System.out.println("Updated Appointment Details: " + appointment);
    }

    public static void main(String[] args) {
        System.out.println("Appointment Reschedule System - 11:20 AM +0530, Wednesday, July 30, 2025");
        initializeSampleData();

        // Reschedule sample appointments
        rescheduleAppointment(); // Reschedule Disna's appointment
        rescheduleAppointment(); // Reschedule Dinithi's appointment

        // Display all appointments
        System.out.println("\nAll Updated Appointments:");
        for (Appointment appointment : appointments.values()) {
            System.out.println(appointment);
        }
    }
}