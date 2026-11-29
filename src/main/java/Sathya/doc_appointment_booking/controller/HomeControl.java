
package Sathya.doc_appointment_booking.controller;

import Sathya.doc_appointment_booking.service.AppointmentService;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
@Controller
public class HomeControl {

    private final AppointmentService appointmentService;

    public HomeControl(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/")
     public String home(Model model) {

       
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();


        if (authentication != null && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken)) {
            model.addAttribute("username", authentication.getName());
        }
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
