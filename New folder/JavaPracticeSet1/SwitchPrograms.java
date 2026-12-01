import java.util.Scanner;

public class SwitchPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nSWITCH STATEMENTS");
            System.out.println("1. Calculator");
            System.out.println("2. Day of week");
            System.out.println("3. Month name");
            System.out.println("4. Vowel check");
            System.out.println("5. Product category bill");
            System.out.println("0. Exit");
            System.out.print("Enter question number: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter first number, operator (+ - * /), second number: ");
                    double a = sc.nextDouble();
                    char op = sc.next().charAt(0);
                    double b = sc.nextDouble();
                    switch (op) {
                        case '+': System.out.println("Result: " + (a + b)); break;
                        case '-': System.out.println("Result: " + (a - b)); break;
                        case '*': System.out.println("Result: " + (a * b)); break;
                        case '/':
                            if (b != 0) System.out.println("Result: " + (a / b));
                            else System.out.println("Cannot divide by zero");
                            break;
                        default: System.out.println("Invalid operator");
                    }
                    break;
                case 2:
                    System.out.print("Enter day number (1-7): ");
                    int day = sc.nextInt();
                    switch (day) {
                        case 1: System.out.println("Monday"); break;
                        case 2: System.out.println("Tuesday"); break;
                        case 3: System.out.println("Wednesday"); break;
                        case 4: System.out.println("Thursday"); break;
                        case 5: System.out.println("Friday"); break;
                        case 6: System.out.println("Saturday"); break;
                        case 7: System.out.println("Sunday"); break;
                        default: System.out.println("Invalid day number");
                    }
                    break;
                case 3:
                    System.out.print("Enter month number (1-12): ");
                    int month = sc.nextInt();
                    switch (month) {
                        case 1: System.out.println("January"); break;
                        case 2: System.out.println("February"); break;
                        case 3: System.out.println("March"); break;
                        case 4: System.out.println("April"); break;
                        case 5: System.out.println("May"); break;
                        case 6: System.out.println("June"); break;
                        case 7: System.out.println("July"); break;
                        case 8: System.out.println("August"); break;
                        case 9: System.out.println("September"); break;
                        case 10: System.out.println("October"); break;
                        case 11: System.out.println("November"); break;
                        case 12: System.out.println("December"); break;
                        default: System.out.println("Invalid month number");
                    }
                    break;
                case 4:
                    System.out.print("Enter a character: ");
                    char ch = Character.toLowerCase(sc.next().charAt(0));
                    switch (ch) {
                        case 'a': case 'e': case 'i': case 'o': case 'u':
                            System.out.println("Vowel"); break;
                        default: System.out.println("Consonant or not an alphabet");
                    }
                    break;
                case 5:
                    System.out.println("Categories: 1. Electronics  2. Clothing  3. Grocery");
                    System.out.print("Enter category number and product price: ");
                    int category = sc.nextInt();
                    double price = sc.nextDouble();
                    double rate;
                    switch (category) {
                        case 1: rate = 0.18; break;
                        case 2: rate = 0.05; break;
                        case 3: rate = 0.02; break;
                        default:
                            System.out.println("Invalid category");
                            break;
                    }
                    if (category >= 1 && category <= 3) {
                        switch (category) {
                            case 1: rate = 0.18; break;
                            case 2: rate = 0.05; break;
                            default: rate = 0.02;
                        }
                        System.out.println("Final bill: " + (price + price * rate));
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
