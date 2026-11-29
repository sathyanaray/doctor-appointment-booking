
package Sathya.doc_appointment_booking.repository;

import Sathya.doc_appointment_booking.entity.Doctor;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepo extends JpaRepository<Doctor, Long> {

    List<Doctor> findByAvailableTrue();

    Optional<Doctor> findByUserUsername(String username);
}
