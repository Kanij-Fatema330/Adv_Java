package com.example.store.service;
import com.example.store.DomainLayer.Registration;
import com.example.store.DomainLayer.RegistrationStatus;
import com.example.store.repository.RegistrationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class RegistrationService {
    private final RegistrationRepository registrationRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public RegistrationService(RegistrationRepository registrationRepository,
                               StudentService studentService,
                               CourseService courseService) {
        this.registrationRepository = registrationRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    public Optional<Registration> getRegistrationById(Long id) {
        return registrationRepository.findById(id);
    }

    public Registration createRegistration(Registration registration) {
        if (studentService.getStudentById(registration.getStudentId()).isEmpty()) {
            throw new IllegalArgumentException("Invalid Student ID: " + registration.getStudentId());
        }
        if (courseService.getCourseById(registration.getCourseId()).isEmpty()) {
            throw new IllegalArgumentException("Invalid Course ID: " + registration.getCourseId());
        }
        if (registration.getRegistrationDate() == null) {
            registration.setRegistrationDate(LocalDate.now());
        }
        if (registration.getStatus() == null) {
            registration.setStatus(RegistrationStatus.Pending);
        }
        return registrationRepository.save(registration);
    }

    public Optional<Registration> updateRegistration(Long id, Registration registration) {
        return registrationRepository.update(id, registration);
    }

    public boolean deleteRegistration(Long id) {
        return registrationRepository.deleteById(id);
    }
}