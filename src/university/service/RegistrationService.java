package university.service;

import university.exception.StudentNotFoundException;
import university.model.Registration;

import java.time.LocalDate;
public class RegistrationService {

    private final DataStore db;
    private final StudentService studentService;
    private final CourseService courseService;

    public RegistrationService(DataStore db, StudentService studentService, CourseService courseService) {
        this.db = db;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public void registerStudentToCourse(int studentId, int courseId) throws StudentNotFoundException {
        // ensure student exists
        studentService.searchStudent(studentId);

        // ensure course exists
        if (!courseService.courseExists(courseId)) {
            throw new IllegalArgumentException("Course not found: " + courseId);
        }

        if (db.regCount == db.registrations.length) {
            System.out.println("Registrations array is full!");
            return;
        }

        db.registrations[db.regCount++] = new Registration(studentId, courseId, LocalDate.now());
    }

    public void viewRegistrations() {
        for (int i = 0; i < db.regCount; i++) {
            Registration r = db.registrations[i];
            System.out.println("StudentID=" + r.getStudentId()
                    + " CourseID=" + r.getCourseId()
                    + " Date=" + r.getRegistrationDate());
        }
    }

}
