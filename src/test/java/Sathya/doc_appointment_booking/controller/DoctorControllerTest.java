
package Sathya.doc_appointment_booking.controller;

import Sathya.doc_appointment_booking.entity.Doctor;
import Sathya.doc_appointment_booking.repository.DoctorRepo;
import Sathya.doc_appointment_booking.repository.AppointmentRepo;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;
import java.util.Collections;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class DoctorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DoctorRepo doctorRepo;

    @MockitoBean
    private AppointmentRepo appointmentRepo;

    @Test
    @WithMockUser(username = "doctor1", roles = "DOCTOR")
    void doctorCanViewDashboard() throws Exception {

        Doctor doctor = mock(Doctor.class);
        when(doctor.getId()).thenReturn(1L);

        when(doctorRepo.findByUserUsername("doctor1"))
                .thenReturn(Optional.of(doctor));

        when(appointmentRepo
                .findByDoctorIdOrderByAppointmentDateDescAppointmentTimeDesc(1L))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/doctor/dashboard"))
                .andExpect(status().isOk())
                .andExpect(view().name("doctor-dashboard"));
    }
}
