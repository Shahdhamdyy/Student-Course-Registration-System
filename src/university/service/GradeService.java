package university.service;

import university.exception.StudentNotFoundException;
import university.model.GradeStatus;
import university.model.Student;


public class GradeService {
    private final DataStore db;
    private final StudentService studentService;

    public GradeService(DataStore db, StudentService studentService) {
        this.db = db;
        this.studentService = studentService;
    }

    public void assignGrade(int studentId, double grade) throws StudentNotFoundException {
        Student s = studentService.searchStudent(studentId);
        s.setGrade(grade);
    }

    public double calculateAverage() {
        if (db.studentCount == 0) return 0;

        double sum = 0;
        for (int i = 0; i < db.studentCount; i++) {
            sum += db.students[i].getGrade();
        }
        return sum / db.studentCount;
    }

    public GradeStatus getStatus(double avg) {
        if (avg >= 50) return GradeStatus.PASS;
        return GradeStatus.FAIL;
    }

}
