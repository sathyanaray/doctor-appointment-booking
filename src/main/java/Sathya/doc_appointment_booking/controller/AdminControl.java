
package Sathya.doc_appointment_booking.controller;

import Sathya.doc_appointment_booking.repository.AppUserRepo;
import Sathya.doc_appointment_booking.repository.AppointmentRepo;
import Sathya.doc_appointment_booking.repository.DoctorRepo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminControl {

    private final AppUserRepo appUserRepo;
    private final DoctorRepo doctorRepo;
    private final AppointmentRepo appointmentRepo;

    public AdminControl( AppUserRepo appUserRepo,DoctorRepo doctorRepo,AppointmentRepo appointmentRepo) {
        this.appUserRepo = appUserRepo;
        this.doctorRepo = doctorRepo;
        this.appointmentRepo = appointmentRepo;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("users", appUserRepo.findAll());
        model.addAttribute("doctors", doctorRepo.findAll());
        model.addAttribute( "appointments",appointmentRepo.findAllByOrderByAppointmentDateDescAppointmentTimeDesc()
        );

        model.addAttribute("userCount", appUserRepo.count());
        model.addAttribute("doctorCount", doctorRepo.count());
        model.addAttribute("appointmentCount", appointmentRepo.count());

        return "admin-dashboard";
    }
}
