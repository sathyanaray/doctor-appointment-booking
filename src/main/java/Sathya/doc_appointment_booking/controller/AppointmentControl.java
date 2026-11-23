
package Sathya.doc_appointment_booking.controller;

import Sathya.doc_appointment_booking.entity.AppUser;
import Sathya.doc_appointment_booking.repository.AppUserRepo;
import Sathya.doc_appointment_booking.service.AppointmentService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
public class AppointmentControl {

    private final AppointmentService appointmentService;
    private final AppUserRepo appUserRepo;

    public AppointmentControl(
            AppointmentService appointmentService,
            AppUserRepo appUserRepo) {
        this.appointmentService = appointmentService;
        this.appUserRepo = appUserRepo;
    }

    @GetMapping("/appointments/new")
    public String showBookingForm(Model model) {
        model.addAttribute(
                "doctors",
                appointmentService.getAvailableDoctors()
        );

        model.addAttribute("today", LocalDate.now());

        return "book-appointment";
    }

    @PostMapping("/appointments")
    public String bookAppointment(
            @RequestParam Long doctorId,
            @RequestParam LocalDate appointmentDate,
            @RequestParam LocalTime appointmentTime,
            @RequestParam(required = false) String reason,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            AppUser patient = appUserRepo
                    .findByUsername(authentication.getName())
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Patient account not found."
                            ));

            appointmentService.bookAppointment(
                    patient,
                    doctorId,
                    appointmentDate,
                    appointmentTime,
                    reason
            );

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Your appointment has been booked successfully."
            );

            return "redirect:/appointments";

        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", ex.getMessage()
            );

            return "redirect:/appointments/new";
        }
    }

    @GetMapping("/appointments")
    public String myAppointments(
            Authentication authentication,
            Model model) {

        AppUser patient = appUserRepo
                .findByUsername(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Patient account not found."
                        ));

        model.addAttribute(
                "appointments",
                appointmentService.getPatientAppointments(
                        patient.getId()
                )
        );

        return "appointments";
    }


 @PostMapping("/appointments/{id}/cancel")
    public String cancelAppointment(
            @PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            AppUser patient = appUserRepo
                    .findByUsername(authentication.getName())
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Patient account not found."
                            ));

            appointmentService.cancelAppointment(
                    id,
                    patient.getId()
            );

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Appointment cancelled successfully."
            );

        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", ex.getMessage()
            );
        }

        return "redirect:/appointments";
    }
}

