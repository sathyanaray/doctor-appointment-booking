
package Sathya.doc_appointment_booking.service;

import Sathya.doc_appointment_booking.entity.AppUser;
import Sathya.doc_appointment_booking.repository.AppUserRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RegistrationServiceTest {

    private AppUserRepo appUserRepo;
    private PasswordEncoder passwordEncoder;
    private RegistrationService registrationService;

    @BeforeEach
    void setUp() {
        appUserRepo = mock(AppUserRepo.class);
        passwordEncoder = new BCryptPasswordEncoder();
        registrationService =
                new RegistrationService(appUserRepo, passwordEncoder);
    }

    @Test
    void shouldRegisterValidUser() {
        when(appUserRepo.existsByUsername("testuser"))
                .thenReturn(false);
        when(appUserRepo.existsByEmail("test@example.com"))
                .thenReturn(false);
        when(appUserRepo.save(any(AppUser.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        AppUser user = registrationService.register(
                "testuser", "test@example.com", "Password123");

        assertEquals("testuser", user.getUsername());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("ROLE_PATIENT", user.getRole());
        assertTrue(passwordEncoder.matches(
                "Password123", user.getPassword()));
    }

    @Test
    void shouldRejectDuplicateUsername() {
        when(appUserRepo.existsByUsername("testuser"))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> registrationService.register(
                        "testuser", "test@example.com", "Password123"));

        verify(appUserRepo, never()).save(any(AppUser.class));
    }

    @Test
    void shouldRejectInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> registrationService.register(
                        "testuser", "invalid-email", "Password123"));

        verify(appUserRepo, never()).save(any(AppUser.class));
    }

    @Test
    void shouldRejectShortPassword() {
        assertThrows(IllegalArgumentException.class,
                () -> registrationService.register(
                        "testuser", "test@example.com", "123"));

        verify(appUserRepo, never()).save(any(AppUser.class));
    }
}
