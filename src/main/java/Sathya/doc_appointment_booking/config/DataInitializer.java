
package Sathya.doc_appointment_booking.config;

import Sathya.doc_appointment_booking.entity.Doctor;
import Sathya.doc_appointment_booking.repository.DoctorRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeDoctors(DoctorRepo doctorRepo) {
        return args -> {
            if (doctorRepo.count() == 0) {

                doctorRepo.save(new Doctor(
                        "Dr. Arun Kumar",
                        "Cardiology",
                        "Chennai",
                        true
                ));

                doctorRepo.save(new Doctor(
                        "Dr. Priya Sharma",
                        "Dermatology",
                        "Chennai",
                        true
                ));

                doctorRepo.save(new Doctor(
                        "Dr. Rahul Menon",
                        "General Medicine",
                        "Dublin",
                        true
                ));

                System.out.println("Sample doctors added successfully.");
            }
        };
    }
}
