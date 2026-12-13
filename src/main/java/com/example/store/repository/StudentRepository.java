package com.example.store.repository;
import com.example.store.DomainLayer.Student;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {
    private static final List<Student> students = new ArrayList<>();
    private static long currentId = 1;

    static {
        students.add(new Student(currentId++, "Kanij Fatema", "kanis@aiub.edu", "01711000001", "CSE"));
        students.add(new Student(currentId++, "Nargis Fatema", "nargis@aiub.edu", "01711000002", "IPE"));
    }

    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public Optional<Student> findById(Long id) {
        return students.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public Student save(Student student) {
        student.setId(currentId++);
        students.add(student);
        return student;
    }

    public Optional<Student> update(Long id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                updatedStudent.setId(id);
                students.set(i, updatedStudent);
                return Optional.of(updatedStudent);
            }
        }
        return Optional.empty();
    }

    public boolean deleteById(Long id) {
        return students.removeIf(s -> s.getId().equals(id));
    }
}