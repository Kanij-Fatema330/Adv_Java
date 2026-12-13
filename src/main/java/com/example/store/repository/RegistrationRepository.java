package com.example.store.repository;
import com.example.store.DomainLayer.Registration;
import com.example.store.DomainLayer.RegistrationStatus;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class RegistrationRepository {
    private static final List<Registration> registrations = new ArrayList<>();
    private static long currentId = 1;

    static {
        registrations.add(new Registration(currentId++, 1L, 1L, LocalDate.of(2026, 9, 10), RegistrationStatus.Confirmed));
        registrations.add(new Registration(currentId++, 1L, 2L, LocalDate.of(2026, 9, 11), RegistrationStatus.Confirmed));
        registrations.add(new Registration(currentId++, 2L, 1L, LocalDate.of(2026, 9, 12), RegistrationStatus.Pending));
    }

    public List<Registration> findAll() {
        return new ArrayList<>(registrations);
    }

    public Optional<Registration> findById(Long id) {
        return registrations.stream().filter(r -> r.getId().equals(id)).findFirst();
    }

    public Registration save(Registration registration) {
        registration.setId(currentId++);
        registrations.add(registration);
        return registration;
    }

    public Optional<Registration> update(Long id, Registration updatedRegistration) {
        for (int i = 0; i < registrations.size(); i++) {
            if (registrations.get(i).getId().equals(id)) {
                updatedRegistration.setId(id);
                registrations.set(i, updatedRegistration);
                return Optional.of(updatedRegistration);
            }
        }
        return Optional.empty();
    }

    public boolean deleteById(Long id) {
        return registrations.removeIf(r -> r.getId().equals(id));
    }
}