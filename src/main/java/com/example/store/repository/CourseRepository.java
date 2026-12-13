package com.example.store.repository;
import com.example.store.DomainLayer.Course;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {
    private static final List<Course> courses = new ArrayList<>();
    private static long currentId = 1;

    static {
        courses.add(new Course(currentId++, "CSE111", "Advanced Programming in Web Technology", 3, "Fall 2026"));
        courses.add(new Course(currentId++, "CSE112", "Advanced Programming in Java", 3, "Fall 2026"));
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public Optional<Course> findById(Long id) {
        return courses.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Course save(Course course) {
        course.setId(currentId++);
        courses.add(course);
        return course;
    }

    public Optional<Course> update(Long id, Course updatedCourse) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                updatedCourse.setId(id);
                courses.set(i, updatedCourse);
                return Optional.of(updatedCourse);
            }
        }
        return Optional.empty();
    }

    public boolean deleteById(Long id) {
        return courses.removeIf(c -> c.getId().equals(id));
    }
}