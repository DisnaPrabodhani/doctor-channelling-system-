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
    private String address;

    public Patient(String id, String name, String mobile, String address) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.address = address;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getMobile() { return mobile; }
    public String getAddress() { return address; }

    @Override
    public String toString() {
        return "Patient{id='" + id + "', name='" + name + "', mobile='" + mobile + "', address='" + address + "'}";
    }
}

class Doctor {
    private String id;
    private String name;
    private String specialization;
    private ArrayList<String> availableSlots;
    private double visitFee;

    public Doctor(String id, String name, String specialization, ArrayList<String> availableSlots, double visitFee) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.availableSlots = availableSlots;
        this.visitFee = visitFee;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public ArrayList<String> getAvailableSlots() { return availableSlots; }
    public void removeSlot(String slot) { availableSlots.remove(slot); }
    public void addSlot(String slot) { availableSlots.add(slot); }
    public double getVisitFee() { return visitFee; }

    @Override
    public String toString() {
        return "Doctor{id='" + id + "', name='" + name + "', specialization='" + specialization + "', availableSlots=" + availableSlots + ", visitFee=" + visitFee + "}";
    }
}

class HomeVisit {
    private String id;
    private String patientId;
    private String doctorId;
    private String slot;
    private String address;
    private LocalDateTime scheduledTime;
    private boolean isCompleted;

    public HomeVisit(String id, String patientId, String doctorId, String slot, String address) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.slot = slot;
        this.address = address;
        this.scheduledTime = LocalDateTime.now();
        this.isCompleted = false;
    }

    public String getId() { return id; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public String getSlot() { return slot; }
    public String getAddress() { return address; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { this.isCompleted = completed; }

    @Override
    public String toString() {
        return "HomeVisit{id='" + id + "', patientId='" + patientId + "', doctorId='" + doctorId + "', slot='" + slot + "', address='" + address + "', scheduledTime=" + scheduledTime + ", isCompleted=" + isCompleted + "}";
    }
}

public class HomeVisitManagement {
    private static Map<String, Patient> patients = new HashMap<>();
    private static Map<String, Doctor> doctors = new HashMap<>();
    private static Map<String, HomeVisit> homeVisits = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    private static void initializeSampleData() {
        // Sample patients with addresses
        patients.put("P1001", new Patient("P1001", "John Doe", "0712345678", "123 Main St, Colombo"));
        patients.put("P1002", new Patient("P1002", "Jane Smith", "0723456789", "456 High St, Kandy"));

        // Sample doctors
        ArrayList<String> slotsDisna = new ArrayList<>(List.of("9:00-10:00", "10:00-11:00"));
        doctors.put("D101", new Doctor("D101", "Disna", "Cardiology", slotsDisna, 100.0));
        ArrayList<String> slotsDinithi = new ArrayList<>(List.of("11:00-12:00", "12:00-13:00"));
        doctors.put("D102", new Doctor("D102", "Dinithi", "Neurology", slotsDinithi, 120.0));

        // Sample home visits
        homeVisits.put("HV1001", new HomeVisit("HV1001", "P1001", "D101", "9:00-10:00", "123 Main St, Colombo"));
        doctors.get("D101").removeSlot("9:00-10:00");
        homeVisits.put("HV1002", new HomeVisit("HV1002", "P1002", "D102", "11:00-12:00", "456 High St, Kandy"));
        doctors.get("D102").removeSlot("11:00-12:00");
    }

    private static void scheduleHomeVisit() {
        System.out.println("\nAvailable Doctors:");
        for (Doctor doctor : doctors.values()) {
            System.out.println(doctor);
        }

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine().trim();
        if (!patients.containsKey(patientId)) {
            System.out.println("Patient not found!");
            return;
        }

        System.out.print("Enter Doctor ID: ");
        String doctorId = scanner.nextLine().trim();
        Doctor doctor = doctors.get(doctorId);
        if (doctor == null) {
            System.out.println("Doctor not found!");
            return;
        }

        System.out.print("Enter Preferred Slot (e.g., 10:00-11:00): ");
        String slot = scanner.nextLine().trim();
        if (!doctor.getAvailableSlots().contains(slot)) {
            System.out.println("Slot not available for this doctor!");
            return;
        }

        System.out.print("Enter Address: ");
        String address = scanner.nextLine().trim();
        if (address.isEmpty()) {
            System.out.println("Address cannot be empty!");
            return;
        }

        String visitId = "HV" + (homeVisits.size() + 1001);
        HomeVisit visit = new HomeVisit(visitId, patientId, doctorId, slot, address);
        homeVisits.put(visitId, visit);
        doctor.removeSlot(slot);

        System.out.println("Home visit scheduled successfully!");
        System.out.println("Notification: Dear " + patients.get(patientId).getName() + ", Dr. " + doctor.getName() + " will visit you at " + address + " during " + slot + " for a fee of $" + doctor.getVisitFee() + ".");
        System.out.println("Visit Details: " + visit);
    }

    private static void viewAllHomeVisits() {
        if (homeVisits.isEmpty()) {
            System.out.println("No home visits scheduled.");
            return;
        }

        System.out.println("\nAll Scheduled Home Visits:");
        for (HomeVisit visit : homeVisits.values()) {
            Patient patient = patients.get(visit.getPatientId());
            Doctor doctor = doctors.get(visit.getDoctorId());
            System.out.println("Visit ID: " + visit.getId());
            System.out.println("Patient: " + (patient != null ? patient.getName() : "Unknown"));
            System.out.println("Doctor: " + (doctor != null ? "Dr. " + doctor.getName() : "Unknown"));
            System.out.println("Slot: " + visit.getSlot());
            System.out.println("Address: " + visit.getAddress());
            System.out.println("Scheduled Time: " + visit.getScheduledTime());
            System.out.println("Completed: " + visit.isCompleted());
            System.out.println("------------------------");
        }
    }

    private static void cancelHomeVisit() {
        System.out.println("\nCurrent Home Visits:");
        for (HomeVisit visit : homeVisits.values()) {
            System.out.println(visit);
        }

        System.out.print("Enter Visit ID to cancel: ");
        String visitId = scanner.nextLine().trim();

        HomeVisit visit = homeVisits.get(visitId);
        if (visit == null) {
            System.out.println("Visit not found!");
            return;
        }

        Patient patient = patients.get(visit.getPatientId());
        Doctor doctor = doctors.get(visit.getDoctorId());
        if (patient == null || doctor == null) {
            System.out.println("Invalid visit data!");
            return;
        }

        homeVisits.remove(visitId);
        doctor.addSlot(visit.getSlot());

        System.out.println("Home visit cancelled successfully!");
        System.out.println("Notification: Dear " + patient.getName() + ", your home visit with Dr. " + doctor.getName() + " at " + visit.getAddress() + " during " + visit.getSlot() + " has been cancelled.");
        System.out.println("Cancelled Visit Details: " + visit);
    }

    public static void main(String[] args) {
        System.out.println("Home Visit Management System - 11:57 AM +0530, Wednesday, July 30, 2025");
        initializeSampleData();

        // Schedule a new home visit
        scheduleHomeVisit();

        // View all home visits
        viewAllHomeVisits();

        // Cancel a home visit
        cancelHomeVisit();
    }
}