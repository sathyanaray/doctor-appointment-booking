package Sathya.doc_appointment_booking.service;

import Sathya.doc_appointment_booking.repository.AppUserRepo;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LoginAttemptService {

    private final AppUserRepo appUserRepo;
    private final int maxFailedAttempts;
    private final long lockMinutes;

    public LoginAttemptService(
            AppUserRepo appUserRepo,
            @Value("${app.security.max-failed-attempts:5}") int maxFailedAttempts,
            @Value("${app.security.lock-minutes:15}") long lockMinutes) {
        this.appUserRepo = appUserRepo;
        this.maxFailedAttempts = maxFailedAttempts;
        this.lockMinutes = lockMinutes;
    }
      @EventListener
    @Transactional
    public void onFailure(AuthenticationFailureBadCredentialsEvent event) {
        appUserRepo.findByUsername(event.getAuthentication().getName())
                .ifPresent(user -> {
                    int attempts = user.getFailedAttempts() + 1;
                    if (attempts >= maxFailedAttempts) {
                        user.setLockUntil(
                                LocalDateTime.now().plusMinutes(lockMinutes));
                        attempts = 0;
                    }
                    user.setFailedAttempts(attempts);
                    appUserRepo.save(user);
                });
    }
      @EventListener
    @Transactional
    public void onSuccess(AuthenticationSuccessEvent event) {
        appUserRepo.findByUsername(event.getAuthentication().getName())
                .filter(u -> u.getFailedAttempts() > 0 || u.getLockUntil() != null)
                .ifPresent(user -> {
                    user.setFailedAttempts(0);
                    user.setLockUntil(null);
                    appUserRepo.save(user);
                });
    }
}