
package Sathya.doc_appointment_booking.service;

import Sathya.doc_appointment_booking.entity.AppUser;
import Sathya.doc_appointment_booking.repository.AppUserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    private final AppUserRepo appUserRepo;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(
            AppUserRepo appUserRepo,
            PasswordEncoder passwordEncoder) {
        this.appUserRepo = appUserRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser register(
            String username,
            String email,
            String password) {

        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Username cannot be empty.");
        }

        if (email == null || email.trim().isEmpty()
                || !email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException(
                    "Please enter a valid email address.");
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters.");
        }

        String cleanUsername = username.trim();
        String cleanEmail = email.trim();

        if (appUserRepo.existsByUsername(cleanUsername)) {
            throw new IllegalArgumentException(
                    "Username already exists.");
        }

        if (appUserRepo.existsByEmail(cleanEmail)) {
            throw new IllegalArgumentException(
                    "Email is already registered.");
        }

        AppUser user = new AppUser();
        user.setUsername(cleanUsername);
        user.setEmail(cleanEmail);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("ROLE_PATIENT");

        
        return appUserRepo.save(user);
        
    }
}
