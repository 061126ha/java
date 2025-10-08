package hoc;
import java.util.Scanner;
public class Check{
    public static Scanner sc = new Scanner(System.in);
    public static int inputInt(String st) {
    int value;
    boolean valid;
    do {
        System.out.print(st);
        String input = sc.nextLine();
        try {
            value = Integer.parseInt(input);
            valid = true;
        } catch (NumberFormatException e) {
            System.out.println("Nhap lai");
            valid = false;
            value = 0;
        }
    } while (!valid);
    return value;
    }
    public static String inputString(String st) {
        System.out.print(st);
        return sc.nextLine();
    }
    public static int inputInt1(String st, int min, int max) {
        while (true) {
            int value = inputInt(st);
            if (value >= min && value <= max) {
                return value;
            } else {
                System.out.print("Khong hop le");
            }
        }
    }
}

