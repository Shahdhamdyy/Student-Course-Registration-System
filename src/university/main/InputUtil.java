package university.main;
import java.util.Scanner;

public class InputUtil {

    private static final Scanner sc = new Scanner(System.in);

    public static int readInt(String prompt) {
        System.out.print(prompt);
        int x = sc.nextInt();
        sc.nextLine();
        return x;
    }

    public static double readDouble(String prompt) {
        System.out.print(prompt);
        double x = sc.nextDouble();
        sc.nextLine();
        return x;
    }

    public static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

}
