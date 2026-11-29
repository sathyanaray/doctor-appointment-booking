
package Sathya.doc_appointment_booking.service;

import Sathya.doc_appointment_booking.entity.Appointment;
import Sathya.doc_appointment_booking.entity.AppUser;
import Sathya.doc_appointment_booking.entity.Doctor;
import Sathya.doc_appointment_booking.repository.AppointmentRepo;
import Sathya.doc_appointment_booking.repository.DoctorRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepo appointmentRepo;
    private final DoctorRepo doctorRepo;

    public AppointmentService(
            AppointmentRepo appointmentRepo,
            DoctorRepo doctorRepo) {
        this.appointmentRepo = appointmentRepo;
        this.doctorRepo = doctorRepo;
    }

    public List<Doctor> getAvailableDoctors() {
        return doctorRepo.findByAvailableTrue();
    }

    public List<Appointment> getPatientAppointments(Long patientId) {
        return appointmentRepo
                .findByPatientIdOrderByAppointmentDateDescAppointmentTimeDesc(
                        patientId);
    }

    @Transactional
    public Appointment bookAppointment(
            AppUser patient,
            Long doctorId,
            LocalDate appointmentDate,
            LocalTime appointmentTime,
            String reason) {

        if (appointmentDate == null || appointmentDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Please select today or a future date.");
        }

        if (appointmentTime == null) {
            throw new IllegalArgumentException(
                    "Please select an appointment time.");
        }

        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Doctor not found."));

        if (!doctor.isAvailable()) {
            throw new IllegalArgumentException(
                    "This doctor is currently unavailable.");
        }

        boolean slotTaken = appointmentRepo
                .existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatus(
                        doctorId, appointmentDate, appointmentTime, "BOOKED");

        if (slotTaken) {
            throw new IllegalArgumentException(
                    "This appointment slot is already booked.");
        }

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(appointmentDate);
        appointment.setAppointmentTime(appointmentTime);
        appointment.setReason(reason);
        appointment.setStatus("BOOKED");

        return appointmentRepo.save(appointment);
    }

    @Transactional
    public void cancelAppointment(Long appointmentId, Long patientId) {
        Appointment appointment = appointmentRepo
                .findByIdAndPatientId(appointmentId, patientId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Appointment not found."));

        appointment.setStatus("CANCELLED");
        appointmentRepo.save(appointment);
    }
}
