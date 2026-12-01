import java.util.Scanner;

public class NumberPrograms {
    static Scanner sc = new Scanner(System.in);

    static int digitPowerSum(int n, int power) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            int value = 1;
            for (int i = 1; i <= power; i++) value *= digit;
            sum += value;
            n /= 10;
        }
        return sum;
    }

    static int digitFactorialSum(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10, fact = 1;
            for (int i = 1; i <= digit; i++) fact *= i;
            sum += fact;
            n /= 10;
        }
        return sum;
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) if (n % i == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nNUMBER-BASED PROGRAMS");
            System.out.println("1. Palindrome number");
            System.out.println("2. Armstrong number");
            System.out.println("3. Prime number");
            System.out.println("4. Prime numbers 1 to 100");
            System.out.println("5. Factors of a number");
            System.out.println("6. GCD of two numbers");
            System.out.println("7. LCM of two numbers");
            System.out.println("8. Fibonacci series");
            System.out.println("9. Perfect number");
            System.out.println("10. Strong number");
            System.out.println("0. Exit");
            System.out.print("Enter question number: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    int n = sc.nextInt(), temp = n, reverse = 0;
                    while (temp > 0) { reverse = reverse * 10 + temp % 10; temp /= 10; }
                    System.out.println(n >= 0 && n == reverse ? "Palindrome" : "Not a palindrome");
                    break;
                case 2:
                    System.out.print("Enter number: ");
                    n = sc.nextInt();
                    if (n < 0) System.out.println("Not an Armstrong number");
                    else {
                        int digits = String.valueOf(n).length();
                        System.out.println(digitPowerSum(n, digits) == n ? "Armstrong number" : "Not an Armstrong number");
                    }
                    break;
                case 3:
                    System.out.print("Enter number: ");
                    n = sc.nextInt();
                    System.out.println(isPrime(n) ? "Prime number" : "Not a prime number");
                    break;
                case 4:
                    for (int i = 2; i <= 100; i++) if (isPrime(i)) System.out.print(i + " ");
                    System.out.println();
                    break;
                case 5:
                    System.out.print("Enter positive number: ");
                    n = sc.nextInt();
                    if (n <= 0) System.out.println("Enter a positive number");
                    else {
                        for (int i = 1; i <= n; i++) if (n % i == 0) System.out.print(i + " ");
                        System.out.println();
                    }
                    break;
                case 6:
                    System.out.print("Enter two numbers: ");
                    int a = Math.abs(sc.nextInt()), b = Math.abs(sc.nextInt());
                    int x = a, y = b;
                    while (y != 0) { int r = x % y; x = y; y = r; }
                    System.out.println("GCD: " + x);
                    break;
                case 7:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextInt(); b = sc.nextInt();
                    x = Math.abs(a); y = Math.abs(b);
                    while (y != 0) { int r = x % y; x = y; y = r; }
                    long lcm = (a == 0 || b == 0) ? 0 : Math.abs((long) a / x * b);
                    System.out.println("LCM: " + lcm);
                    break;
                case 8:
                    System.out.print("Enter number of terms: ");
                    int terms = sc.nextInt();
                    long first = 0, second = 1;
                    for (int i = 1; i <= terms; i++) {
                        System.out.print(first + " ");
                        long next = first + second; first = second; second = next;
                    }
                    System.out.println();
                    break;
                case 9:
                    System.out.print("Enter number: ");
                    n = sc.nextInt();
                    int factorSum = 0;
                    for (int i = 1; i <= n / 2; i++) if (n > 0 && n % i == 0) factorSum += i;
                    System.out.println(n > 0 && factorSum == n ? "Perfect number" : "Not a perfect number");
                    break;
                case 10:
                    System.out.print("Enter number: ");
                    n = sc.nextInt();
                    System.out.println(n >= 0 && digitFactorialSum(n) == n ? "Strong number" : "Not a strong number");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
