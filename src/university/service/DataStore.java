package university.service;
import university.model.Course;
import university.model.Registration;
import university.model.Student;
public class DataStore {

    public Student[] students = new Student[50];
    public int studentCount = 0;

    public Course[] courses = new Course[20];
    public int courseCount = 0;

    public Registration[] registrations = new Registration[200];
    public int regCount = 0;

}
