import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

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
    public String getSpecialization() { return specialization; }
    public ArrayList<String> getAvailableSlots() { return availableSlots; }
    public double getConsultationFee() { return consultationFee; }

    @Override
    public String toString() {
        return "Doctor{id='" + id + "', name='" + name + "', specialization='" + specialization +
               "', availableSlots=" + availableSlots + ", consultationFee=" + consultationFee + "}";
    }
}

public class DoctorRegistrationSystem {
    private static Map<String, Doctor> doctors = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    private static void printSeparator() {
        System.out.println("--------------------------------");
    }

    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text + " ".repeat(Math.max(0, padding));
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine());
    }

    // Registers a new doctor by collecting input and storing in system
    public static void registerDoctor() {
        printSeparator();
        System.out.println(centerText("DOCTOR REGISTRATION", 70));
        printSeparator();

        String id = "D" + (doctors.size() + 101);
        System.out.println("Generated Doctor ID: " + id);

        // Collect doctor data from user
        String name = getStringInput("Doctor name: ");
        String specialization = getStringInput("Specialization: ");
        System.out.println("Time slots (comma separated, e.g., 9:00-10:00,11:00-12:00):");
        String slotsInput = scanner.nextLine();
        ArrayList<String> availableSlots = new ArrayList<>(Arrays.asList(slotsInput.split(",")));
        double consultationFee = getDoubleInput("Consultation fee: ");

        // Store doctor in HashMap
        Doctor doctor = new Doctor(id, name, specialization, availableSlots, consultationFee);
        doctors.put(id, doctor);

        printSeparator();
        System.out.println(centerText("Doctor registered successfully!", 70));
        System.out.println("Doctor ID: " + id);
        System.out.println("Name: Dr. " + name);
        System.out.println("Specialization: " + specialization);
        printSeparator();
    }

    public static void main(String[] args) {
        System.out.println("Doctor Registration System - " + java.time.LocalDateTime.now());
        registerDoctor();

        System.out.println("\nAll Registered Doctors:");
        for (Doctor doctor : doctors.values()) {
            System.out.println(doctor);
        }
    }
}