package university.model;
import java.time.LocalDate;
public class Registration {
        private int studentId;
        private int courseId;
        private LocalDate registrationDate;

        public Registration(int studentId, int courseId, LocalDate registrationDate) {
            this.studentId = studentId;
            this.courseId = courseId;
            this.registrationDate = registrationDate;
        }

        public int getStudentId() { return studentId; }
        public int getCourseId() { return courseId; }
        public LocalDate getRegistrationDate() { return registrationDate; }
}
