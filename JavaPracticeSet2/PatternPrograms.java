import java.util.Scanner;

public class PatternPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nSECTION 6 - PATTERN PROGRAMS");
            System.out.println("1. Binary triangle pattern");
            System.out.println("2. Alphabet triangle pattern");
            System.out.println("3. Reverse number triangle");
            System.out.println("4. Number pyramid");
            System.out.println("5. Hollow square");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> binaryPattern();
                case 2 -> alphabetPattern();
                case 3 -> reverseNumberPattern();
                case 4 -> numberPyramid();
                case 5 -> hollowSquare();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void binaryPattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++)
                System.out.print((i + j) % 2 == 0 ? "1" : "0");
            System.out.println();
        }
    }

    static void alphabetPattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 0; j < i; j++) System.out.print((char)('A' + j));
            System.out.println();
        }
    }

    static void reverseNumberPattern() {
        for (int i = 5; i >= 1; i--) {
            for (int j = i; j >= 1; j--) System.out.print(j);
            System.out.println();
        }
    }

    static void numberPyramid() {
        for (int i = 1; i <= 5; i++) {
            for (int s = 1; s <= 5 - i; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print(j);
            for (int j = i - 1; j >= 1; j--) System.out.print(j);
            System.out.println();
        }
    }

    static void hollowSquare() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 1 || i == 5 || j == 1 || j == 5) System.out.print("*");
                else System.out.print(" ");
            }
            System.out.println();
        }
    }
}
