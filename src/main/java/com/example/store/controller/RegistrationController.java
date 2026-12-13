package com.example.store.controller;
import com.example.store.DomainLayer.Registration;
import com.example.store.service.RegistrationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping
    public List<Registration> getAll() {
        return registrationService.getAllRegistrations();
    }

    @GetMapping("/{id}")
    public Registration getById(@PathVariable Long id) {
        return registrationService.getRegistrationById(id).orElse(null);
    }

    @PostMapping
    public Registration create(@RequestBody Registration registration) {
        return registrationService.createRegistration(registration);
    }

    @PutMapping("/{id}")
    public Registration update(@PathVariable Long id, @RequestBody Registration registration) {
        return registrationService.updateRegistration(id, registration).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        registrationService.deleteRegistration(id);
    }
}