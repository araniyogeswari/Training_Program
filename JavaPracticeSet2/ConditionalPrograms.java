import java.util.Scanner;

public class ConditionalPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nSECTION 2 - CONDITIONAL STATEMENTS");
            System.out.println("1. Driving license eligibility");
            System.out.println("2. Character classification");
            System.out.println("3. Middle of three different numbers");
            System.out.println("4. Valid triangle");
            System.out.println("5. Triangle type");
            System.out.println("6. Electricity bill");
            System.out.println("7. Exam eligibility");
            System.out.println("8. Number digit category");
            System.out.println("9. Employee bonus");
            System.out.println("10. Days in a month");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> drivingLicense();
                case 2 -> classifyCharacter();
                case 3 -> middleNumber();
                case 4 -> validTriangle();
                case 5 -> triangleType();
                case 6 -> electricityBill();
                case 7 -> examEligibility();
                case 8 -> digitCategory();
                case 9 -> employeeBonus();
                case 10 -> monthDays();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void drivingLicense() {
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.println(age >= 18 ? "Eligible for driving license" : "Not eligible");
    }

    static void classifyCharacter() {
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        if (ch >= 'A' && ch <= 'Z') System.out.println("Uppercase letter");
        else if (ch >= 'a' && ch <= 'z') System.out.println("Lowercase letter");
        else if (ch >= '0' && ch <= '9') System.out.println("Digit");
        else System.out.println("Special character");
    }

    static void middleNumber() {
        System.out.print("Enter three different numbers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        if ((a > b && a < c) || (a < b && a > c)) System.out.println("Middle = " + a);
        else if ((b > a && b < c) || (b < a && b > c)) System.out.println("Middle = " + b);
        else System.out.println("Middle = " + c);
    }

    static void validTriangle() {
        System.out.print("Enter three sides: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        boolean valid = a > 0 && b > 0 && c > 0 && a + b > c && a + c > b && b + c > a;
        System.out.println(valid ? "Valid triangle" : "Invalid triangle");
    }

    static void triangleType() {
        System.out.print("Enter three sides: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        if (!(a > 0 && b > 0 && c > 0 && a + b > c && a + c > b && b + c > a)) {
            System.out.println("Invalid triangle");
        } else if (a == b && b == c) System.out.println("Equilateral triangle");
        else if (a == b || b == c || a == c) System.out.println("Isosceles triangle");
        else System.out.println("Scalene triangle");
    }

    static void electricityBill() {
        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();
        if (units < 0) { System.out.println("Units cannot be negative"); return; }
        double bill;
        if (units <= 100) bill = units * 2.0;
        else if (units <= 200) bill = 100 * 2.0 + (units - 100) * 3.0;
        else bill = 100 * 2.0 + 100 * 3.0 + (units - 200) * 5.0;
        System.out.println("Electricity bill = Rs. " + bill);
    }

    static void examEligibility() {
        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();
        System.out.println(attendance >= 75 ? "Eligible for exam" : "Not eligible for exam");
    }

    static void digitCategory() {
        System.out.print("Enter an integer: ");
        long n = sc.nextLong();
        long value = Math.abs(n);
        if (value < 10) System.out.println("One-digit number");
        else if (value < 100) System.out.println("Two-digit number");
        else if (value < 1000) System.out.println("Three-digit number");
        else System.out.println("More-than-three-digit number");
    }

    static void employeeBonus() {
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter years of experience: ");
        int years = sc.nextInt();
        double rate;
        if (years < 0) { System.out.println("Experience cannot be negative"); return; }
        if (years < 2) rate = 5;
        else if (years < 5) rate = 10;
        else rate = 15;
        double bonus = salary * rate / 100;
        System.out.println("Bonus = " + bonus + " (" + rate + "%)");
        System.out.println("Salary with bonus = " + (salary + bonus));
    }

    static void monthDays() {
        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();
        System.out.print("Enter year: ");
        int year = sc.nextInt();
        if (month == 2) {
            boolean leap = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
            System.out.println(leap ? "29 days" : "28 days");
        } else if (month == 4 || month == 6 || month == 9 || month == 11) System.out.println("30 days");
        else if (month >= 1 && month <= 12) System.out.println("31 days");
        else System.out.println("Invalid month");
    }
}
