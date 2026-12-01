import java.util.Scanner;

public class BasicPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nSECTION 1 - BASIC INPUT, OUTPUT & OPERATORS");
            System.out.println("1. Bill after discount");
            System.out.println("2. Convert days into years, weeks and days");
            System.out.println("3. Perimeter of square");
            System.out.println("4. Volume of cube");
            System.out.println("5. Gross salary");
            System.out.println("6. Percentage of five subjects");
            System.out.println("7. Convert minutes into hours and minutes");
            System.out.println("8. Total product price");
            System.out.println("9. Remainder");
            System.out.println("10. Amount after GST");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> billAfterDiscount();
                case 2 -> convertDays();
                case 3 -> perimeterSquare();
                case 4 -> volumeCube();
                case 5 -> grossSalary();
                case 6 -> percentage();
                case 7 -> convertMinutes();
                case 8 -> productPrice();
                case 9 -> remainder();
                case 10 -> amountWithGst();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void billAfterDiscount() {
        System.out.print("Enter bill amount: ");
        double bill = sc.nextDouble();
        System.out.print("Enter discount percentage: ");
        double discount = sc.nextDouble();
        double finalAmount = bill - bill * discount / 100;
        System.out.println("Final bill amount = " + finalAmount);
    }

    static void convertDays() {
        System.out.print("Enter number of days: ");
        int days = sc.nextInt();
        int years = days / 365;
        int remaining = days % 365;
        int weeks = remaining / 7;
        int extraDays = remaining % 7;
        System.out.println("Years = " + years + ", Weeks = " + weeks + ", Days = " + extraDays);
    }

    static void perimeterSquare() {
        System.out.print("Enter side: ");
        double side = sc.nextDouble();
        System.out.println("Perimeter = " + (4 * side));
    }

    static void volumeCube() {
        System.out.print("Enter side: ");
        double side = sc.nextDouble();
        System.out.println("Volume = " + (side * side * side));
    }

    static void grossSalary() {
        System.out.print("Enter basic salary: ");
        double basic = sc.nextDouble();
        System.out.print("Enter HRA: ");
        double hra = sc.nextDouble();
        System.out.print("Enter DA: ");
        double da = sc.nextDouble();
        System.out.println("Gross salary = " + (basic + hra + da));
    }

    static void percentage() {
        double total = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter subject " + i + " marks (out of 100): ");
            total += sc.nextDouble();
        }
        System.out.println("Percentage = " + (total / 500 * 100) + "%");
    }

    static void convertMinutes() {
        System.out.print("Enter minutes: ");
        int minutes = sc.nextInt();
        System.out.println((minutes / 60) + " hours and " + (minutes % 60) + " minutes");
    }

    static void productPrice() {
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        System.out.print("Enter unit price: ");
        double price = sc.nextDouble();
        System.out.println("Total price = " + (quantity * price));
    }

    static void remainder() {
        System.out.print("Enter dividend: ");
        int a = sc.nextInt();
        System.out.print("Enter divisor: ");
        int b = sc.nextInt();
        if (b == 0) System.out.println("Division by zero is not allowed");
        else System.out.println("Remainder = " + (a % b));
    }

    static void amountWithGst() {
        System.out.print("Enter product price: ");
        double price = sc.nextDouble();
        System.out.print("Enter GST percentage: ");
        double gst = sc.nextDouble();
        System.out.println("Final amount = " + (price + price * gst / 100));
    }
}
