import java.util.Scanner;

public class LoopPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nSECTION 4 - LOOPING STATEMENTS");
            System.out.println("1. Numbers divisible by 3");
            System.out.println("2. Product of digits");
            System.out.println("3. First and last digit");
            System.out.println("4. Count even and odd digits");
            System.out.println("5. Squares from 1 to N");
            System.out.println("6. Cubes from 1 to N");
            System.out.println("7. Sum of odd numbers");
            System.out.println("8. Power without Math.pow()");
            System.out.println("9. Sum until zero");
            System.out.println("10. First N multiples in reverse");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> divisibleByThree();
                case 2 -> productOfDigits();
                case 3 -> firstLastDigit();
                case 4 -> countEvenOddDigits();
                case 5 -> squares();
                case 6 -> cubes();
                case 7 -> sumOdd();
                case 8 -> power();
                case 9 -> sumUntilZero();
                case 10 -> reverseMultiples();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void divisibleByThree() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) if (i % 3 == 0) System.out.print(i + " ");
        System.out.println();
    }

    static void productOfDigits() {
        System.out.print("Enter number: ");
        long n = Math.abs(sc.nextLong());
        long product = 1;
        if (n == 0) product = 0;
        while (n > 0) { product *= n % 10; n /= 10; }
        System.out.println("Product of digits = " + product);
    }

    static void firstLastDigit() {
        System.out.print("Enter number: ");
        long n = Math.abs(sc.nextLong());
        long last = n % 10, first = n;
        while (first >= 10) first /= 10;
        System.out.println("First digit = " + first + ", Last digit = " + last);
    }

    static void countEvenOddDigits() {
        System.out.print("Enter number: ");
        long n = Math.abs(sc.nextLong());
        int even = 0, odd = 0;
        if (n == 0) even = 1;
        while (n > 0) {
            int digit = (int)(n % 10);
            if (digit % 2 == 0) even++; else odd++;
            n /= 10;
        }
        System.out.println("Even digits = " + even + ", Odd digits = " + odd);
    }

    static void squares() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) System.out.println(i + " square = " + (i * i));
    }

    static void cubes() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) System.out.println(i + " cube = " + (i * i * i));
    }

    static void sumOdd() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        long sum = 0;
        for (int i = 1; i <= n; i += 2) sum += i;
        System.out.println("Sum of odd numbers = " + sum);
    }

    static void power() {
        System.out.print("Enter base and non-negative exponent: ");
        long base = sc.nextLong();
        int exponent = sc.nextInt();
        if (exponent < 0) { System.out.println("Exponent must be non-negative"); return; }
        long result = 1;
        for (int i = 1; i <= exponent; i++) result *= base;
        System.out.println("Result = " + result);
    }

    static void sumUntilZero() {
        long sum = 0;
        while (true) {
            System.out.print("Enter a number (0 to stop): ");
            int n = sc.nextInt();
            if (n == 0) break;
            sum += n;
        }
        System.out.println("Sum = " + sum);
    }

    static void reverseMultiples() {
        System.out.print("Enter number and N: ");
        int number = sc.nextInt(), n = sc.nextInt();
        for (int i = n; i >= 1; i--) System.out.print((number * i) + " ");
        System.out.println();
    }
}
