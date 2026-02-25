package university.model;

public class Student extends Person implements Displayable {
    private int id;
    private double grade;

    public Student(int id, String name) {
        super(name);
        this.id = id;
        this.grade = 0;
    }

    public int getId() { return id; }
    public double getGrade() { return grade; }

    public void setGrade(double grade) { this.grade = grade; }

    @Override
    public void displayInfo() {
        System.out.println("Student: " + id + " - " + name + " - grade: " + grade);
    }
}