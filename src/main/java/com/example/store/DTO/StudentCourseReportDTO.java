package com.example.store.DTO;
import com.example.store.DomainLayer.RegistrationStatus;
import java.time.LocalDate;
import java.util.List;

public class StudentCourseReportDTO {
    private Long studentId;
    private String studentName;
    private String studentEmail;
    private String department;
    private List<RegisteredCourseDetail> registeredCourses;

    public StudentCourseReportDTO() {}

    public StudentCourseReportDTO(Long studentId, String studentName, String studentEmail,
                                  String department, List<RegisteredCourseDetail> registeredCourses) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.department = department;
        this.registeredCourses = registeredCourses;
    }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentEmail() { return studentEmail; }
    public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public List<RegisteredCourseDetail> getRegisteredCourses() { return registeredCourses; }
    public void setRegisteredCourses(List<RegisteredCourseDetail> registeredCourses) { this.registeredCourses = registeredCourses; }

    public static class RegisteredCourseDetail {
        private Long registrationId;
        private LocalDate registrationDate;
        private RegistrationStatus status;
        private Long courseId;
        private String courseCode;
        private String courseName;
        private Integer credit;
        private String semester;

        public RegisteredCourseDetail() {}

        public RegisteredCourseDetail(Long registrationId, LocalDate registrationDate, RegistrationStatus status,
                                      Long courseId, String courseCode, String courseName,
                                      Integer credit, String semester) {
            this.registrationId = registrationId;
            this.registrationDate = registrationDate;
            this.status = status;
            this.courseId = courseId;
            this.courseCode = courseCode;
            this.courseName = courseName;
            this.credit = credit;
            this.semester = semester;
        }

        public Long getRegistrationId() { return registrationId; }
        public void setRegistrationId(Long registrationId) { this.registrationId = registrationId; }

        public LocalDate getRegistrationDate() { return registrationDate; }
        public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }

        public RegistrationStatus getStatus() { return status; }
        public void setStatus(RegistrationStatus status) { this.status = status; }

        public Long getCourseId() { return courseId; }
        public void setCourseId(Long courseId) { this.courseId = courseId; }

        public String getCourseCode() { return courseCode; }
        public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

        public String getCourseName() { return courseName; }
        public void setCourseName(String courseName) { this.courseName = courseName; }

        public Integer getCredit() { return credit; }
        public void setCredit(Integer credit) { this.credit = credit; }

        public String getSemester() { return semester; }
        public void setSemester(String semester) { this.semester = semester; }
    }
}