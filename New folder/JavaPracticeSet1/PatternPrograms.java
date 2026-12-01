import java.util.Scanner;

public class PatternPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nPATTERN PROGRAMS");
            System.out.println("1. Increasing star triangle");
            System.out.println("2. Decreasing star triangle");
            System.out.println("3. Number triangle");
            System.out.println("4. Repeated number triangle");
            System.out.println("5. Centered star pyramid");
            System.out.println("0. Exit");
            System.out.print("Enter question number: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= i; j++) System.out.print("*");
                        System.out.println();
                    }
                    break;
                case 2:
                    for (int i = 5; i >= 1; i--) {
                        for (int j = 1; j <= i; j++) System.out.print("*");
                        System.out.println();
                    }
                    break;
                case 3:
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= i; j++) System.out.print(j);
                        System.out.println();
                    }
                    break;
                case 4:
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= i; j++) System.out.print(i);
                        System.out.println();
                    }
                    break;
                case 5:
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= 5 - i; j++) System.out.print(" ");
                        for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
                        System.out.println();
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
