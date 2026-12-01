import java.util.Scanner;

public class BasicPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nBASIC INPUT, OUTPUT & OPERATORS");
            System.out.println("1. Print name, age and department");
            System.out.println("2. Sum of two numbers");
            System.out.println("3. Arithmetic operations");
            System.out.println("4. Area of rectangle");
            System.out.println("5. Area of circle");
            System.out.println("6. Celsius to Fahrenheit");
            System.out.println("7. Swap using third variable");
            System.out.println("8. Swap without third variable");
            System.out.println("9. Simple interest");
            System.out.println("10. Average of five numbers");
            System.out.println("0. Exit");
            System.out.print("Enter question number: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter department: ");
                    String department = sc.next();
                    System.out.println("Name: " + name);
                    System.out.println("Age: " + age);
                    System.out.println("Department: " + department);
                    break;
                case 2:
                    System.out.print("Enter two numbers: ");
                    int a = sc.nextInt(), b = sc.nextInt();
                    System.out.println("Sum: " + (a + b));
                    break;
                case 3:
                    System.out.print("Enter two numbers: ");
                    double x = sc.nextDouble(), y = sc.nextDouble();
                    System.out.println("Addition: " + (x + y));
                    System.out.println("Subtraction: " + (x - y));
                    System.out.println("Multiplication: " + (x * y));
                    if (y != 0) System.out.println("Division: " + (x / y));
                    else System.out.println("Division is not possible by zero");
                    break;
                case 4:
                    System.out.print("Enter length and breadth: ");
                    double length = sc.nextDouble(), breadth = sc.nextDouble();
                    System.out.println("Area: " + (length * breadth));
                    break;
                case 5:
                    System.out.print("Enter radius: ");
                    double radius = sc.nextDouble();
                    System.out.println("Area: " + (Math.PI * radius * radius));
                    break;
                case 6:
                    System.out.print("Enter temperature in Celsius: ");
                    double celsius = sc.nextDouble();
                    System.out.println("Fahrenheit: " + ((celsius * 9 / 5) + 32));
                    break;
                case 7:
                    System.out.print("Enter two numbers: ");
                    int first = sc.nextInt(), second = sc.nextInt();
                    int temp = first;
                    first = second;
                    second = temp;
                    System.out.println("After swapping: " + first + " " + second);
                    break;
                case 8:
                    System.out.print("Enter two numbers: ");
                    int n1 = sc.nextInt(), n2 = sc.nextInt();
                    n1 = n1 + n2;
                    n2 = n1 - n2;
                    n1 = n1 - n2;
                    System.out.println("After swapping: " + n1 + " " + n2);
                    break;
                case 9:
                    System.out.print("Enter principal, rate and time: ");
                    double principal = sc.nextDouble(), rate = sc.nextDouble(), time = sc.nextDouble();
                    System.out.println("Simple Interest: " + (principal * rate * time / 100));
                    break;
                case 10:
                    double sum = 0;
                    System.out.println("Enter five numbers:");
                    for (int i = 1; i <= 5; i++) sum += sc.nextDouble();
                    System.out.println("Average: " + (sum / 5));
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
