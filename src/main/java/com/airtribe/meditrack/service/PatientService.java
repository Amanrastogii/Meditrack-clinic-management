package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.CSVUtil;
import java.util.*;

public class PatientService {

    private Map<String, Patient> patientMap = new HashMap<>();

    // CREATE
    public void addPatient(Patient patient) {
        if (patientMap.containsKey(patient.getId())) {
            throw new InvalidDataException("Patient already exists!");
        }
        patientMap.put(patient.getId(), patient);
    }

    // READ (by ID)
    public Patient getPatientById(String id) {
        Patient patient = patientMap.get(id);
        if (patient == null) {
            throw new InvalidDataException("Patient not found!");
        }
        return patient;
    }

    // READ ALL
    public List<Patient> getAllPatients() {
        return new ArrayList<>(patientMap.values());
    }

    // DELETE
    public void removePatient(String id) {
        if (!patientMap.containsKey(id)) {
            throw new InvalidDataException("Patient not found!");
        }
        patientMap.remove(id);
    }

    // Search by Name
    public List<Patient> searchPatient(String name) {
        List<Patient> result = new ArrayList<>();

        for (Patient p : patientMap.values()) {
            if (p.getName().equalsIgnoreCase(name)) {
                result.add(p);
            }
        }

        return result;
    }

    // Search by Age
    public List<Patient> searchPatient(int age) {
        List<Patient> result = new ArrayList<>();

        for (Patient p : patientMap.values()) {
            if (p.getAge() == age) {
                result.add(p);
            }
        }

        return result;
    }


    public void savePatientsToFile(String filePath) {

        List<String> lines = patientMap.values()
                .stream()
                .map(p -> p.getId() + "," +
                        p.getName() + "," +
                        p.getAge() + "," +
                        p.getDisease())
                .toList();

        CSVUtil.writeToCSV(filePath, lines);
    }

    public void loadPatientsFromFile(String filePath) {

        List<String> lines = CSVUtil.readFromCSV(filePath);

        for (String line : lines) {
            String[] parts = line.split(",");

            if (parts.length == 4) {

                Patient patient = new Patient(
                        parts[0],
                        parts[1],
                        Integer.parseInt(parts[2]),
                        parts[3]
                );

                patientMap.put(patient.getId(), patient);
            }
        }
    }

}
