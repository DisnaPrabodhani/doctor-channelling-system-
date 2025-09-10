import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Patient {
    private String id;
    private String name;
    private String mobile;
    private String email;
    private String city;
    private int age;
    private String medicalHistory;
    private LocalDateTime registrationTime;

    public Patient(String id, String name, String mobile, String email, String city, int age, String medicalHistory) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.city = city;
        this.age = age;
        this.medicalHistory = medicalHistory;
        this.registrationTime = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getMobile() { return mobile; }
    public String getEmail() { return email; }
    public String getCity() { return city; }
    public int getAge() { return age; }
    public String getMedicalHistory() { return medicalHistory; }
    public LocalDateTime getRegistrationTime() { return registrationTime; }

    @Override
    public String toString() {
        return "Patient{id='" + id + "', name='" + name + "', mobile='" + mobile + "', email='" + email +
               "', city='" + city + "', age=" + age + ", medicalHistory='" + medicalHistory +
               "', registrationTime=" + registrationTime + "}";
    }
}

public class PatientRegistration {
    private static Map<String, Patient> patients = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void registerPatient() {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Mobile: ");
        String mobile = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter City: ");
        String city = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Medical History: ");
        String medicalHistory = scanner.nextLine();

        Patient patient = new Patient(id, name, mobile, email, city, age, medicalHistory);
        patients.put(id, patient);

        System.out.println("\nPatient Registered Successfully!");
        System.out.println("Details: " + patient);
    }

    public static void main(String[] args) {
        System.out.println("Patient Registration System - " + LocalDateTime.now());
        registerPatient();

        System.out.println("\nAll Registered Patients:");
        for (Patient patient : patients.values()) {
            System.out.println(patient);
        }
    }
}