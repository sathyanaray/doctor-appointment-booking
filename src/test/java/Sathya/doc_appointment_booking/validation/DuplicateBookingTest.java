
package Sathya.doc_appointment_booking.validation;

import Sathya.doc_appointment_booking.entity.AppUser;
import Sathya.doc_appointment_booking.entity.Doctor;
import Sathya.doc_appointment_booking.repository.AppointmentRepo;
import Sathya.doc_appointment_booking.repository.DoctorRepo;
import Sathya.doc_appointment_booking.service.AppointmentService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DuplicateBookingTest {

    @Mock
    private AppointmentRepo appointmentRepo;

    @Mock
    private DoctorRepo doctorRepo;

    @InjectMocks
    private AppointmentService appointmentService;

    @Test
    void shouldRejectAlreadyBookedSlot() {
        AppUser patient = new AppUser();
        Doctor doctor = mock(Doctor.class);

        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(10, 0);

        when(doctorRepo.findById(1L))
                .thenReturn(Optional.of(doctor));

        when(doctor.isAvailable()).thenReturn(true);

        when(appointmentRepo
                .existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatus(
                        1L, date, time, "BOOKED"))
                .thenReturn(true);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> appointmentService.bookAppointment(
                        patient, 1L, date, time, "General checkup"
                )
        );

        assertEquals(
                "This appointment slot is already booked.",
                exception.getMessage()
        );

        verify(appointmentRepo, never()).save(any());
    }
}
