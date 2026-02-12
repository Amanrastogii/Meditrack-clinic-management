package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import java.util.stream.Collectors;
import java.util.*;

public class AppointmentService {

    private Map<String, Appointment> appointmentMap = new HashMap<>();

    // CREATE
    public void createAppointment(Appointment appointment) {
        appointmentMap.put(appointment.getId(), appointment);
    }

    // READ
    public Appointment getAppointment(String id) {
        Appointment appointment = appointmentMap.get(id);

        if (appointment == null) {
            throw new AppointmentNotFoundException("Appointment not found!");
        }

        return appointment;
    }

    // CONFIRM
    public void confirmAppointment(String id) {
        Appointment appointment = getAppointment(id);
        appointment.confirm();
    }

    // CANCEL
    public void cancelAppointment(String id) {
        Appointment appointment = getAppointment(id);
        appointment.cancel();
    }

    // VIEW ALL
    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(appointmentMap.values());
    }

    // Filter by status
    public List<Appointment> getAppointmentsByStatus(AppointmentStatus status) {
        List<Appointment> result = new ArrayList<>();

        for (Appointment a : appointmentMap.values()) {
            if (a.getStatus() == status) {
                result.add(a);
            }
        }

        return result;
    }

    public Map<String, Long> getAppointmentCountPerDoctor() {
        return appointmentMap.values()
                .stream()
                .collect(Collectors.groupingBy(
                        a -> a.getDoctor().getName(),
                        Collectors.counting()
                ));
    }
}
