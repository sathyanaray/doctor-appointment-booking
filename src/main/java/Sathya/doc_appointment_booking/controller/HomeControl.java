
package Sathya.doc_appointment_booking.controller;

import Sathya.doc_appointment_booking.service.AppointmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeControl {

    private final AppointmentService appointmentService;

    public HomeControl(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/doctors")
    public String doctors(Model model) {
        model.addAttribute(
                "doctors",
                appointmentService.getAvailableDoctors()
        );

        return "doctors";
    }
}
