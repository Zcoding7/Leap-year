import java.util.Scanner;
public class leapyear {
    public static void main(String[] args) {
        System.out.print("Enter a year: ");
        try (Scanner scanner = new Scanner(System.in)) {
            int year = scanner.nextInt();

            if (isLeapYear(year)) {
                System.out.println(year + " is a leap year.");
            } else {
                System.out.println(year + " is not a leap year.");
            }
        }
    }

    public static boolean isLeapYear(int year) {
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                return year % 400 == 0;
            }
            return true;
        }
        return false;
    }
}
