package university.service;
import university.model.Course;

public class CourseService {
    private final DataStore db;

    public CourseService(DataStore db) {
        this.db = db;
    }

    public void addCourse(int id, String name) {
        if (db.courseCount == db.courses.length) {
            System.out.println("Courses array is full!");
            return;
        }
        db.courses[db.courseCount++] = new Course(id, name);
    }

    public void viewCourses() {
        for (int i = 0; i < db.courseCount; i++) {
            System.out.println(db.courses[i].getCourseId() + " - " + db.courses[i].getCourseName());
        }
    }

    public boolean courseExists(int courseId) {
        for (int i = 0; i < db.courseCount; i++) {
            if (db.courses[i].getCourseId() == courseId) return true;
        }
        return false;
    }

}
