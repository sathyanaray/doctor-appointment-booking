
package Sathya.doc_appointment_booking.controller;

import Sathya.doc_appointment_booking.repository.AppUserRepo;
import Sathya.doc_appointment_booking.repository.DoctorRepo;
import Sathya.doc_appointment_booking.repository.AppointmentRepo;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AppUserRepo appUserRepo;

    @MockitoBean
    private DoctorRepo doctorRepo;

    @MockitoBean
    private AppointmentRepo appointmentRepo;

    @Test
    @WithMockUser(username = "admin1", roles = "ADMIN")
    void adminCanViewDashboard() throws Exception {

        when(appUserRepo.findAll()).thenReturn(Collections.emptyList());
        when(doctorRepo.findAll()).thenReturn(Collections.emptyList());

        when(appointmentRepo
                .findAllByOrderByAppointmentDateDescAppointmentTimeDesc())
                .thenReturn(Collections.emptyList());

        when(appUserRepo.count()).thenReturn(0L);
        when(doctorRepo.count()).thenReturn(0L);
        when(appointmentRepo.count()).thenReturn(0L);

        mockMvc.perform(get("/admin/dashboard"))
                .andExpect(status().isOk())
                .andExpect(view().name("admin-dashboard"));
    }

    @Test
    @WithMockUser(username = "patient1", roles = "PATIENT")
    void patientCannotAccessAdminDashboard() throws Exception {

        mockMvc.perform(get("/admin/dashboard"))
                .andExpect(status().isForbidden());
    }
}
