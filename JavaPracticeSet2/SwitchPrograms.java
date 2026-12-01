import java.util.Scanner;

public class SwitchPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nSECTION 3 - SWITCH STATEMENTS");
            System.out.println("1. Days in a month");
            System.out.println("2. Area calculator");
            System.out.println("3. Kilometers conversion");
            System.out.println("4. Temperature converter");
            System.out.println("5. Restaurant bill");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> daysInMonth();
                case 2 -> areaCalculator();
                case 3 -> kilometerConverter();
                case 4 -> temperatureConverter();
                case 5 -> restaurantBill();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void daysInMonth() {
        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();
        int days = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> 28;
            default -> -1;
        };
        if (days == -1) System.out.println("Invalid month");
        else System.out.println("Days = " + days);
    }

    static void areaCalculator() {
        System.out.println("1. Circle  2. Rectangle  3. Triangle");
        System.out.print("Choose shape: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1 -> {
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();
                System.out.println("Area = " + (Math.PI * r * r));
            }
            case 2 -> {
                System.out.print("Enter length and breadth: ");
                double l = sc.nextDouble(), b = sc.nextDouble();
                System.out.println("Area = " + (l * b));
            }
            case 3 -> {
                System.out.print("Enter base and height: ");
                double b = sc.nextDouble(), h = sc.nextDouble();
                System.out.println("Area = " + (0.5 * b * h));
            }
            default -> System.out.println("Invalid shape");
        }
    }

    static void kilometerConverter() {
        System.out.println("1. Meters  2. Centimeters  3. Miles");
        System.out.print("Choose conversion: ");
        int choice = sc.nextInt();
        System.out.print("Enter kilometers: ");
        double km = sc.nextDouble();
        switch (choice) {
            case 1 -> System.out.println("Meters = " + (km * 1000));
            case 2 -> System.out.println("Centimeters = " + (km * 100000));
            case 3 -> System.out.println("Miles = " + (km * 0.621371));
            default -> System.out.println("Invalid choice");
        }
    }

    static void temperatureConverter() {
        System.out.println("1. Celsius to Fahrenheit  2. Fahrenheit to Celsius");
        System.out.print("Choose conversion: ");
        int choice = sc.nextInt();
        System.out.print("Enter temperature: ");
        double t = sc.nextDouble();
        switch (choice) {
            case 1 -> System.out.println("Fahrenheit = " + (t * 9 / 5 + 32));
            case 2 -> System.out.println("Celsius = " + ((t - 32) * 5 / 9));
            default -> System.out.println("Invalid choice");
        }
    }

    static void restaurantBill() {
        System.out.println("1. Idly - Rs.30  2. Dosa - Rs.50  3. Meals - Rs.100  4. Poori - Rs.40");
        System.out.print("Choose food item: ");
        int choice = sc.nextInt();
        int price = switch (choice) {
            case 1 -> 30;
            case 2 -> 50;
            case 3 -> 100;
            case 4 -> 40;
            default -> -1;
        };
        if (price == -1) { System.out.println("Invalid item"); return; }
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        System.out.println("Total bill = Rs. " + (price * quantity));
    }
}
