
package Sathya.doc_appointment_booking.service;

import Sathya.doc_appointment_booking.entity.Appointment;
import Sathya.doc_appointment_booking.repository.AppointmentRepo;
import Sathya.doc_appointment_booking.repository.DoctorRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentCancellationTest {

    @Mock
    private AppointmentRepo appointmentRepo;

    @Mock
    private DoctorRepo doctorRepo;

    @InjectMocks
    private AppointmentService appointmentService;

    @Test
    void patientCanCancelOwnAppointment() {
        Appointment appointment = new Appointment();
        appointment.setStatus("BOOKED");

        when(appointmentRepo.findByIdAndPatientId(1L, 10L))
                .thenReturn(Optional.of(appointment));

        appointmentService.cancelAppointment(1L, 10L);

        assertEquals("CANCELLED", appointment.getStatus());
        verify(appointmentRepo).save(appointment);
    }

    @Test
    void patientCannotCancelAnotherPatientsAppointment() {
        when(appointmentRepo.findByIdAndPatientId(1L, 20L))
                .thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> appointmentService.cancelAppointment(1L, 20L)
        );

        assertEquals("Appointment not found.", exception.getMessage());
        verify(appointmentRepo, never()).save(any());
    }
}
