
package Sathya.doc_appointment_booking.controller;

import Sathya.doc_appointment_booking.entity.AppUser;
import Sathya.doc_appointment_booking.service.AppointmentService;
import Sathya.doc_appointment_booking.repository.AppUserRepo;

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
class AppointmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AppointmentService appointmentService;

    @MockitoBean
    private AppUserRepo appUserRepo;

    @Test
    @WithMockUser(username = "patient1", roles = "PATIENT")
    void shouldDisplayBookingForm() throws Exception {

        when(appointmentService.getAvailableDoctors())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/appointments/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("book-appointment"));
    }

    @Test
    @WithMockUser(username = "patient1", roles = "PATIENT")
    void shouldDisplayPatientAppointments() throws Exception {

        AppUser patient = mock(AppUser.class);
        when(patient.getId()).thenReturn(1L);

        when(appUserRepo.findByUsername("patient1"))
                .thenReturn(Optional.of(patient));

        when(appointmentService.getPatientAppointments(1L))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/appointments"))
                .andExpect(status().isOk())
                .andExpect(view().name("appointments"));
    }
}
