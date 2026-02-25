package university.main;
import java.util.Scanner;

public class InputUtil {

    private static final Scanner sc = new Scanner(System.in);

    public static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int x = sc.nextInt();
                sc.nextLine(); // consume newline
                return x;
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine(); // clear wrong input
            }
        }
    }
    public static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double x = sc.nextDouble();
                sc.nextLine();
                return x;
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            }
        }
    }

    public static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

}
