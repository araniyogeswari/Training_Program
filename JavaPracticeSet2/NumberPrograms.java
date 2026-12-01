import java.util.Scanner;

public class NumberPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nSECTION 5 - NUMBER-BASED PROGRAMS");
            System.out.println("1. Neon number");
            System.out.println("2. Automorphic number");
            System.out.println("3. Harshad number");
            System.out.println("4. Spy number");
            System.out.println("5. Duck number");
            System.out.println("6. Difference between largest and smallest digit");
            System.out.println("7. Armstrong numbers from 1 to 1000");
            System.out.println("8. Sum of proper factors");
            System.out.println("9. Amicable numbers");
            System.out.println("10. Nth prime number");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> neon();
                case 2 -> automorphic();
                case 3 -> harshad();
                case 4 -> spy();
                case 5 -> duck();
                case 6 -> digitDifference();
                case 7 -> armstrongRange();
                case 8 -> properFactorSum();
                case 9 -> amicable();
                case 10 -> nthPrime();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void neon() {
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        if (n < 0) { System.out.println("Enter a non-negative number"); return; }
        int square = n * n, sum = 0;
        while (square > 0) { sum += square % 10; square /= 10; }
        System.out.println(sum == n ? "Neon number" : "Not a neon number");
    }

    static void automorphic() {
        System.out.print("Enter number: ");
        long n = sc.nextLong();
        if (n < 0) { System.out.println("Enter a non-negative number"); return; }
        long square = n * n, temp = n;
        boolean result = true;
        while (temp > 0) {
            if (temp % 10 != square % 10) { result = false; break; }
            temp /= 10;
            square /= 10;
        }
        System.out.println(result ? "Automorphic number" : "Not an automorphic number");
    }

    static void harshad() {
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        if (n <= 0) { System.out.println("Enter a positive number"); return; }
        int sum = digitSum(n);
        System.out.println(n % sum == 0 ? "Harshad number" : "Not a Harshad number");
    }

    static void spy() {
        System.out.print("Enter number: ");
        int n = Math.abs(sc.nextInt()), sum = 0, product = 1;
        if (n == 0) product = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            product *= digit;
            n /= 10;
        }
        System.out.println(sum == product ? "Spy number" : "Not a spy number");
    }

    static void duck() {
        System.out.print("Enter a positive number: ");
        String n = sc.next();
        boolean hasZero = n.length() > 0 && n.charAt(0) != '0' && n.contains("0");
        System.out.println(hasZero ? "Duck number" : "Not a duck number");
    }

    static void digitDifference() {
        System.out.print("Enter number: ");
        long n = Math.abs(sc.nextLong());
        int largest = 0, smallest = 9;
        if (n == 0) smallest = largest = 0;
        while (n > 0) {
            int d = (int)(n % 10);
            if (d > largest) largest = d;
            if (d < smallest) smallest = d;
            n /= 10;
        }
        System.out.println("Difference = " + (largest - smallest));
    }

    static void armstrongRange() {
        System.out.println("Armstrong numbers between 1 and 1000:");
        for (int n = 1; n <= 1000; n++) {
            int digits = String.valueOf(n).length(), temp = n, sum = 0;
            while (temp > 0) {
                int d = temp % 10;
                int power = 1;
                for (int i = 1; i <= digits; i++) power *= d;
                sum += power;
                temp /= 10;
            }
            if (sum == n) System.out.print(n + " ");
        }
        System.out.println();
    }

    static void properFactorSum() {
        System.out.print("Enter positive number: ");
        int n = sc.nextInt();
        if (n <= 0) { System.out.println("Enter a positive number"); return; }
        int sum = 0;
        for (int i = 1; i < n; i++) if (n % i == 0) sum += i;
        System.out.println("Sum of proper factors = " + sum);
    }

    static int properSum(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) if (n % i == 0) sum += i;
        return sum;
    }

    static void amicable() {
        System.out.print("Enter two positive numbers: ");
        int a = sc.nextInt(), b = sc.nextInt();
        if (a <= 0 || b <= 0) { System.out.println("Enter positive numbers"); return; }
        System.out.println(a != b && properSum(a) == b && properSum(b) == a
                ? "Amicable numbers" : "Not amicable numbers");
    }

    static void nthPrime() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        if (n <= 0) { System.out.println("N must be positive"); return; }
        int count = 0, number = 1;
        while (count < n) {
            number++;
            if (isPrime(number)) count++;
        }
        System.out.println("The " + n + "th prime number = " + number);
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) if (n % i == 0) return false;
        return true;
    }

    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) { sum += n % 10; n /= 10; }
        return sum;
    }
}
