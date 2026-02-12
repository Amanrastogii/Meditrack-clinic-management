package com.airtribe.meditrack.entity;

import java.time.LocalDate;

public class Appointment implements Cloneable {

    private String id;
    private Doctor doctor;
    private Patient patient;
    private LocalDate date;
    private AppointmentStatus status;

    public Appointment(String id,
                       Doctor doctor,
                       Patient patient,
                       LocalDate date) {

        this.id = id;
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.status = AppointmentStatus.PENDING;
    }

    public String getId() { return id; }

    public Doctor getDoctor() { return doctor; }

    public Patient getPatient() { return patient; }

    public LocalDate getDate() { return date; }

    public AppointmentStatus getStatus() { return status; }

    public void confirm() {
        this.status = AppointmentStatus.CONFIRMED;
    }

    public void cancel() {
        this.status = AppointmentStatus.CANCELLED;
    }

    // Deep Copy Example
    @Override
    public Appointment clone() {
        try {
            Appointment copy = (Appointment) super.clone();
            copy.patient = patient.clone();
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning failed");
        }
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id='" + id + '\'' +
                ", doctor=" + doctor.getName() +
                ", patient=" + patient.getName() +
                ", date=" + date +
                ", status=" + status +
                '}';
    }
}
