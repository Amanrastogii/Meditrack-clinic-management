package com.airtribe.meditrack;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.strategy.*;
import com.airtribe.meditrack.interfaces.BillingStrategy;
import com.airtribe.meditrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    private static final DoctorService doctorService = new DoctorService();
    private static final PatientService patientService = new PatientService();
    private static final AppointmentService appointmentService = new AppointmentService();
    private static final IdGenerator generator = IdGenerator.getInstance();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MediTrack Menu =====");
            System.out.println("1. Add Doctor");
            System.out.println("2. Add Patient");
            System.out.println("3. View Doctors");
            System.out.println("4. View Patients");
            System.out.println("5. Create Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Generate Bill");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> addDoctor(scanner);
                case 2 -> addPatient(scanner);
                case 3 -> System.out.println(doctorService.getAllDoctors());
                case 4 -> System.out.println(patientService.getAllPatients());
                case 5 -> createAppointment(scanner);
                case 6 -> System.out.println(appointmentService.getAllAppointments());
                case 7 -> generateBill(scanner);
                case 0 -> System.out.println("Exiting MediTrack...");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void addDoctor(Scanner scanner) {
        System.out.print("Enter doctor name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        System.out.print("Enter fee: ");
        double fee = scanner.nextDouble();
        scanner.nextLine();

        Doctor doctor = new Doctor(
                generator.generateId("D"),
                name,
                age,
                Specialization.GENERAL_PHYSICIAN,
                fee
        );

        doctorService.addDoctor(doctor);
        System.out.println("Doctor added successfully.");
    }

    private static void addPatient(Scanner scanner) {
        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter disease: ");
        String disease = scanner.nextLine();

        Patient patient = new Patient(
                generator.generateId("P"),
                name,
                age,
                disease
        );

        patientService.addPatient(patient);
        System.out.println("Patient added successfully.");
    }

    private static void createAppointment(Scanner scanner) {
        if (doctorService.getAllDoctors().isEmpty() ||
                patientService.getAllPatients().isEmpty()) {
            System.out.println("Need at least 1 doctor and 1 patient.");
            return;
        }

        Doctor doctor = doctorService.getAllDoctors().get(0);
        Patient patient = patientService.getAllPatients().get(0);

        Appointment appointment = new Appointment(
                generator.generateId("A"),
                doctor,
                patient,
                LocalDate.now()
        );

        appointmentService.createAppointment(appointment);
        appointmentService.confirmAppointment(appointment.getId());

        System.out.println("Appointment created.");
    }

    private static void generateBill(Scanner scanner) {

        if (appointmentService.getAllAppointments().isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        Appointment appointment = appointmentService.getAllAppointments().get(0);

        BillingStrategy strategy = new RegularBillingStrategy();

        Bill bill = new Bill(
                generator.generateId("B"),
                appointment.getPatient(),
                appointment.getDoctor(),
                appointment.getDoctor().getConsultationFee(),
                strategy
        );

        System.out.println("Generated Bill:");
        System.out.println(bill);
    }
}
