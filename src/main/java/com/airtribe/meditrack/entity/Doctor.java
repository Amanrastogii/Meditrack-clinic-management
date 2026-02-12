package com.airtribe.meditrack.entity;
import com.airtribe.meditrack.entity.Specialization;

public class Doctor extends Person {

    private Specialization specialization;
    private double consultationFee;

    public Doctor(String id, String name, int age,
                  Specialization specialization,
                  double consultationFee) {

        super(id, name, age);   // constructor chaining
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id='" + getId() + '\'' +
                ", name='" + getName() + '\'' +
                ", specialization=" + specialization +
                ", fee=" + consultationFee +
                '}';
    }
}
