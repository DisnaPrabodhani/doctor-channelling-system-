import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Patient {
    private String id;
    private String name;
    private String email;
    private String phone;
    private LocalDateTime registrationTime;

    public Patient(String id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.registrationTime = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public LocalDateTime getRegistrationTime() { return registrationTime; }

    @Override
    public String toString() {
        return "Patient{id='" + id + "', name='" + name + "', registrationTime=" + registrationTime + "}";
    }
}

public class PatientManager {
    private Map<String, Patient> patientMap;
    private List<Patient> patientList;
    private Scanner scanner;

    public PatientManager() {
        this.patientMap = new HashMap<>();
        this.patientList = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public boolean registerPatient(String id, String name, String email, String phone) {
        if (id == null || name == null || email == null || phone == null || id.trim().isEmpty()) {
            System.out.println("Invalid input: All fields must be non-null and id must not be empty.");
            return false;
        }
        if (patientMap.containsKey(id)) {
            System.out.println("Patient with ID " + id + " already exists.");
            return false;
        }

        Patient patient = new Patient(id, name, email, phone);
        patientMap.put(id, patient);
        patientList.add(patient);
        System.out.println("Patient registered successfully: " + patient);
        return true;
    }

    public List<Patient> getAllPatientsOldestToNewest() {
        if (patientList.isEmpty()) {
            System.out.println("No patients registered.");
            return new ArrayList<>();
        }
        List<Patient> sortedList = new ArrayList<>(patientList);
        Collections.sort(sortedList, (p1, p2) -> p1.getRegistrationTime().compareTo(p2.getRegistrationTime()));
        return sortedList;
    }

    public List<Patient> getAllPatientsNewestToOldest() {
        if (patientList.isEmpty()) {
            System.out.println("No patients registered.");
            return new ArrayList<>();
        }
        List<Patient> sortedList = new ArrayList<>(patientList);
        Collections.sort(sortedList, (p1, p2) -> p2.getRegistrationTime().compareTo(p1.getRegistrationTime()));
        return sortedList;
    }

    public Patient getPatientById(String id) {
        if (id == null) {
            System.out.println("Invalid ID: Cannot be null.");
            return null;
        }
        return patientMap.get(id);
    }

    public boolean removePatient(String id) {
        if (id == null || !patientMap.containsKey(id)) {
            System.out.println("Patient with ID " + id + " not found.");
            return false;
        }
        Patient patient = patientMap.remove(id);
        patientList.remove(patient);
        System.out.println("Patient removed successfully: " + patient);
        return true;
    }

    public void startInteractiveMode() {
        while (true) {
            System.out.println("\n1. Register Patient");
            System.out.println("2. View Patients (Oldest to Newest)");
            System.out.println("3. View Patients (Newest to Oldest)");
            System.out.println("4. Remove Patient");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    String id = scanner.nextLine().trim();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine().trim();
                    System.out.print("Enter Phone: ");
                    String phone = scanner.nextLine().trim();
                    registerPatient(id, name, email, phone);
                    break;
                case 2:
                    System.out.println("\nPatients (Oldest to Newest):");
                    for (Patient p : getAllPatientsOldestToNewest()) {
                        System.out.println(p);
                    }
                    break;
                case 3:
                    System.out.println("\nPatients (Newest to Oldest):");
                    for (Patient p : getAllPatientsNewestToOldest()) {
                        System.out.println(p);
                    }
                    break;
                case 4:
                    System.out.print("Enter ID to remove: ");
                    String removeId = scanner.nextLine().trim();
                    removePatient(removeId);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Patient Management System - 01:54 PM +0530, Wednesday, July 30, 2025");
        PatientManager manager = new PatientManager();
        manager.startInteractiveMode();
    }
}