package university.service;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class ReportService {

    private final DataStore db;

    public ReportService(DataStore db) {
        this.db = db;
    }

    public void saveReport() {
        try (FileWriter fw = new FileWriter("report.txt")) {
            fw.write("Report Date: " + LocalDate.now() + "\n");

            for (int i = 0; i < db.studentCount; i++) {
                fw.write(db.students[i].getName() + " : " + db.students[i].getGrade() + "\n");
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}