
package Sathya.doc_appointment_booking.controller;

import Sathya.doc_appointment_booking.entity.Doctor;
import Sathya.doc_appointment_booking.repository.DoctorRepo;
import Sathya.doc_appointment_booking.repository.AppointmentRepo;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/doctor")
public class DoctorControl {

    private final DoctorRepo doctorRepo;
    private final AppointmentRepo appointmentRepo;

    public DoctorControl(
            DoctorRepo doctorRepo,
            AppointmentRepo appointmentRepo) {
        this.doctorRepo = doctorRepo;
        this.appointmentRepo = appointmentRepo;
    }

    @GetMapping("/dashboard")
    public String dashboard(
            Authentication authentication,
            Model model) {

        Doctor doctor = doctorRepo .findByUserUsername(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException( "No doctor profile is linked to this account."));

        model.addAttribute("doctor", doctor);
        model.addAttribute("appointments",
                appointmentRepo.findByDoctorIdOrderByAppointmentDateDescAppointmentTimeDesc(doctor.getId())
);

        return "doctor-dashboard";
    }
}
