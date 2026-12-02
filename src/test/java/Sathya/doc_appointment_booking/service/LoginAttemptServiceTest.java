
package Sathya.doc_appointment_booking.service;

import Sathya.doc_appointment_booking.entity.AppUser;
import Sathya.doc_appointment_booking.repository.AppUserRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LoginAttemptServiceTest {

    private AppUserRepo appUserRepo;
    private LoginAttemptService loginAttemptService;
    private AppUser user;

    @BeforeEach
    void setUp() {
        appUserRepo = mock(AppUserRepo.class);
        loginAttemptService =
                new LoginAttemptService(appUserRepo, 5, 15);

        user = new AppUser();
        user.setUsername("testuser");
        user.setFailedAttempts(0);

        when(appUserRepo.findByUsername("testuser"))
                .thenReturn(Optional.of(user));
    }

    @Test
    void shouldIncrementFailedLoginAttempts() {
        var authentication =
                new UsernamePasswordAuthenticationToken(
                        "testuser", "wrongPassword");

        var event =
                new AuthenticationFailureBadCredentialsEvent(
                        authentication, new BadCredentialsException("Wrong credentials"));

        loginAttemptService.onFailure(event);

        assertEquals(1, user.getFailedAttempts());
        verify(appUserRepo).save(user);
    }

    @Test
    void shouldLockAccountAfterMaximumFailedAttempts() {
        user.setFailedAttempts(4);

        var authentication =
                new UsernamePasswordAuthenticationToken(
                        "testuser", "wrongPassword");

        var event =
                new AuthenticationFailureBadCredentialsEvent(
                        authentication, new BadCredentialsException("Wrong credentials"));

        loginAttemptService.onFailure(event);

        assertEquals(5, user.getFailedAttempts());
        assertNotNull(user.getLockUntil());
    }

    @Test
    void shouldResetAttemptsAfterSuccessfulLogin() {
        user.setFailedAttempts(3);

        var authentication =
                new UsernamePasswordAuthenticationToken(
                        "testuser", "Password123");

        var event = new AuthenticationSuccessEvent(authentication);

        loginAttemptService.onSuccess(event);

        assertEquals(0, user.getFailedAttempts());
        assertNull(user.getLockUntil());
        verify(appUserRepo).save(user);
    }
}
