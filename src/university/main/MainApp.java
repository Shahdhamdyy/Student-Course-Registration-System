package university.main;

import university.exception.StudentNotFoundException;
import university.model.GradeStatus;
import university.service.*;

public class MainApp {

    private static final DataStore db = new DataStore();

    private static final StudentService studentService = new StudentService(db);
    private static final CourseService courseService = new CourseService(db);
    private static final RegistrationService regService =
            new RegistrationService(db, studentService, courseService);
    private static final GradeService gradeService = new GradeService(db, studentService);
    private static final ReportService reportService = new ReportService(db);

    public static void main(String[] args) {

        while (true) {

            MenuPrinter.printMenu();
            int choice = InputUtil.readInt("Choose: ");

            switch (choice) {

                case 1 -> handleAddStudent();
                case 2 -> studentService.viewStudents();
                case 3 -> handleSearchStudent();
                case 4 -> handleAddCourse();
                case 5 -> courseService.viewCourses();
                case 6 -> handleRegister();
                case 7 -> regService.viewRegistrations();
                case 8 -> handleAssignGrade();
                case 9 -> handleAverage();
                case 10 -> handleSaveReport();
                case 11 -> studentService.viewStudentsPolymorphic();

                case 0 -> {
                    System.out.println("Bye!");
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }


    private static void handleAddStudent() {
        int id = InputUtil.readInt("Student ID: ");
        String name = InputUtil.readLine("Student Name: ");
        studentService.addStudent(id, name);
        System.out.println("Student added!");
    }

    private static void handleSearchStudent() {
        int id = InputUtil.readInt("Enter ID: ");
        try {
            System.out.println("Found: " + studentService.searchStudent(id).getName());
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleAddCourse() {
        int cid = InputUtil.readInt("Course ID: ");
        String cname = InputUtil.readLine("Course Name: ");
        courseService.addCourse(cid, cname);
        System.out.println("Course added!");
    }

    private static void handleRegister() {
        int sid = InputUtil.readInt("Student ID: ");
        int cid = InputUtil.readInt("Course ID: ");

        try {
            regService.registerStudentToCourse(sid, cid);
            System.out.println("Registered successfully!");
        } catch (StudentNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleAssignGrade() {
        int sid = InputUtil.readInt("Student ID: ");
        double g = InputUtil.readDouble("Grade: ");

        try {
            gradeService.assignGrade(sid, g);
            System.out.println("Grade assigned!");
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleAverage() {
        double avg = gradeService.calculateAverage();
        GradeStatus status = gradeService.getStatus(avg);
        System.out.println("Average = " + avg);
        System.out.println("Status = " + status);
    }

    private static void handleSaveReport() {
        reportService.saveReport();
        System.out.println("Report saved to report.txt");
    }
}