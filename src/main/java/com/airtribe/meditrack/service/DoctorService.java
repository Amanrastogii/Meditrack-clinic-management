package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;
import java.util.stream.Collectors;
import java.util.*;

public class DoctorService {

    private Map<String, Doctor> doctorMap = new HashMap<>();

    // CREATE
    public void addDoctor(Doctor doctor) {
        if (doctorMap.containsKey(doctor.getId())) {
            throw new InvalidDataException("Doctor already exists!");
        }
        doctorMap.put(doctor.getId(), doctor);
    }

    // READ
    public Doctor getDoctorById(String id) {
        Doctor doctor = doctorMap.get(id);
        if (doctor == null) {
            throw new InvalidDataException("Doctor not found!");
        }
        return doctor;
    }

    // READ ALL
    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctorMap.values());
    }

    // DELETE
    public void removeDoctor(String id) {
        if (!doctorMap.containsKey(id)) {
            throw new InvalidDataException("Doctor not found!");
        }
        doctorMap.remove(id);
    }

    // Search by Specialization

    public List<Doctor> searchBySpecialization(Specialization specialization) {
        return doctorMap.values()
                .stream()
                .filter(d -> d.getSpecialization() == specialization)
                .collect(Collectors.toList());
    }
    public double getAverageConsultationFee() {
        return doctorMap.values()
                .stream()
                .mapToDouble(Doctor::getConsultationFee)
                .average()
                .orElse(0.0);
    }
}
