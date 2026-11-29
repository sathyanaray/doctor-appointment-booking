
package Sathya.doc_appointment_booking.repository;

import Sathya.doc_appointment_booking.entity.Appointment;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepo
        extends JpaRepository<Appointment, Long> {

    List<Appointment>
    findByPatientIdOrderByAppointmentDateDescAppointmentTimeDesc(
            Long patientId);

    boolean existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatus(
            Long doctorId,
            LocalDate appointmentDate,
            LocalTime appointmentTime,
            String status);

    Optional<Appointment> findByIdAndPatientId(
            Long id,
            Long patientId);

    List<Appointment>
    findByDoctorIdOrderByAppointmentDateDescAppointmentTimeDesc(Long doctorId);

    List<Appointment>
    findAllByOrderByAppointmentDateDescAppointmentTimeDesc();
}
