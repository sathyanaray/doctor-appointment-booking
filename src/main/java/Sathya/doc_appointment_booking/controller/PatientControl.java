
package Sathya.doc_appointment_booking.controller;

import Sathya.doc_appointment_booking.entity.AppUser;
import Sathya.doc_appointment_booking.repository.AppUserRepo;
import Sathya.doc_appointment_booking.service.AppointmentService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/patient")
public class PatientControl {

    private final AppUserRepo appUserRepo;
    private final AppointmentService appointmentService;

    public PatientControl(
            AppUserRepo appUserRepo,
            AppointmentService appointmentService) {
        this.appUserRepo = appUserRepo;
        this.appointmentService = appointmentService;
    }

    @GetMapping("/dashboard")
    public String dashboard(
            Authentication authentication,
            Model model) {
                

        AppUser patient = appUserRepo
                .findByUsername(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Patient account not found."));

        model.addAttribute("username", patient.getUsername());
        model.addAttribute(
                "appointments",
                appointmentService.getPatientAppointments(patient.getId())
        );

        return "patient-dashboard";

    }
}
