import java.util.Scanner;

public class LoopPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nLOOPING STATEMENTS");
            System.out.println("1. Print 1 to 100");
            System.out.println("2. Even numbers 1 to 100");
            System.out.println("3. Odd numbers 1 to 100");
            System.out.println("4. Multiplication table");
            System.out.println("5. Sum from 1 to N");
            System.out.println("6. Factorial");
            System.out.println("7. Print 100 to 1");
            System.out.println("8. Count digits");
            System.out.println("9. Sum of digits");
            System.out.println("10. Reverse a number");
            System.out.println("0. Exit");
            System.out.print("Enter question number: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 1; i <= 100; i++) System.out.print(i + " ");
                    System.out.println();
                    break;
                case 2:
                    for (int i = 2; i <= 100; i += 2) System.out.print(i + " ");
                    System.out.println();
                    break;
                case 3:
                    for (int i = 1; i <= 100; i += 2) System.out.print(i + " ");
                    System.out.println();
                    break;
                case 4:
                    System.out.print("Enter number: ");
                    int n = sc.nextInt();
                    for (int i = 1; i <= 10; i++) System.out.println(n + " x " + i + " = " + (n * i));
                    break;
                case 5:
                    System.out.print("Enter N: ");
                    n = sc.nextInt();
                    int sum = 0;
                    for (int i = 1; i <= n; i++) sum += i;
                    System.out.println("Sum: " + sum);
                    break;
                case 6:
                    System.out.print("Enter a non-negative number: ");
                    n = sc.nextInt();
                    if (n < 0) System.out.println("Factorial is not defined for negative numbers");
                    else {
                        long fact = 1;
                        for (int i = 1; i <= n; i++) fact *= i;
                        System.out.println("Factorial: " + fact);
                    }
                    break;
                case 7:
                    for (int i = 100; i >= 1; i--) System.out.print(i + " ");
                    System.out.println();
                    break;
                case 8:
                    System.out.print("Enter number: ");
                    long number = Math.abs(sc.nextLong());
                    int count = number == 0 ? 1 : 0;
                    while (number > 0) { count++; number /= 10; }
                    System.out.println("Number of digits: " + count);
                    break;
                case 9:
                    System.out.print("Enter number: ");
                    number = Math.abs(sc.nextLong());
                    sum = 0;
                    while (number > 0) { sum += number % 10; number /= 10; }
                    System.out.println("Sum of digits: " + sum);
                    break;
                case 10:
                    System.out.print("Enter number: ");
                    number = sc.nextLong();
                    long original = number, reverse = 0, value = Math.abs(number);
                    while (value > 0) { reverse = reverse * 10 + value % 10; value /= 10; }
                    if (original < 0) reverse = -reverse;
                    System.out.println("Reversed number: " + reverse);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
