package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.*;

public class TestRunner {

    public static void main(String[] args) {

        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();

        Doctor doctor = new Doctor("D100", "Test Doctor",
                40, Specialization.CARDIOLOGIST, 500);

        Patient patient = new Patient("P100",
                "Test Patient", 30, "Cold");

        doctorService.addDoctor(doctor);
        patientService.addPatient(patient);

        System.out.println("Doctor test passed: "
                + doctorService.getAllDoctors().size());

        System.out.println("Patient test passed: "
                + patientService.getAllPatients().size());
    }
}
