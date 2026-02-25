package university.service;

import university.exception.StudentNotFoundException;
import university.model.Displayable;
import university.model.Student;

public class StudentService {
    private final DataStore db;

    public StudentService(DataStore db) {
        this.db = db;
    }

    //  overloading
    public void addStudent(int id, String name) {
        if (db.studentCount == db.students.length) {
            System.out.println("Students array is full!");
            return;
        }
        db.students[db.studentCount++] = new Student(id, name);
    }

    public void addStudent(Student s) {
        if (db.studentCount == db.students.length) {
            System.out.println("Students array is full!");
            return;
        }
        db.students[db.studentCount++] = s;
    }

    // display
    public void viewStudents() {
        for (int i = 0; i < db.studentCount; i++) {
            System.out.println(db.students[i].getId() + " - " + db.students[i].getName());
        }
    }

    // Polymorphism example via interface
    public void viewStudentsPolymorphic() {
        for (int i = 0; i < db.studentCount; i++) {
            Displayable d = db.students[i]; // Student IS-A Displayable
            d.displayInfo();
        }
    }

    // recursion search
    public Student searchStudent(int id) throws StudentNotFoundException {
        return searchRecursive(id, 0);
    }

    private Student searchRecursive(int id, int index) throws StudentNotFoundException {
        if (index == db.studentCount) {
            throw new StudentNotFoundException("Student not found: " + id);
        }
        if (db.students[index].getId() == id) {
            return db.students[index];
        }
        return searchRecursive(id, index + 1);
    }
}


