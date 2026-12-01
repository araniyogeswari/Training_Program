import java.util.Scanner;

public class ConditionalPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nCONDITIONAL STATEMENTS");
            System.out.println("1. Positive or negative");
            System.out.println("2. Even or odd");
            System.out.println("3. Largest of two numbers");
            System.out.println("4. Largest of three numbers");
            System.out.println("5. Voting eligibility");
            System.out.println("6. Leap year");
            System.out.println("7. Vowel or consonant");
            System.out.println("8. Pass or fail");
            System.out.println("9. Grade calculation");
            System.out.println("10. Divisible by 5 and 11");
            System.out.println("0. Exit");
            System.out.print("Enter question number: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    int n = sc.nextInt();
                    if (n > 0) System.out.println("Positive");
                    else if (n < 0) System.out.println("Negative");
                    else System.out.println("Zero");
                    break;
                case 2:
                    System.out.print("Enter number: ");
                    n = sc.nextInt();
                    System.out.println(n % 2 == 0 ? "Even" : "Odd");
                    break;
                case 3:
                    System.out.print("Enter two numbers: ");
                    int a = sc.nextInt(), b = sc.nextInt();
                    if (a > b) System.out.println("Largest: " + a);
                    else if (b > a) System.out.println("Largest: " + b);
                    else System.out.println("Both are equal");
                    break;
                case 4:
                    System.out.print("Enter three numbers: ");
                    a = sc.nextInt(); b = sc.nextInt(); int c = sc.nextInt();
                    if (a >= b && a >= c) System.out.println("Largest: " + a);
                    else if (b >= a && b >= c) System.out.println("Largest: " + b);
                    else System.out.println("Largest: " + c);
                    break;
                case 5:
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    System.out.println(age >= 18 ? "Eligible to vote" : "Not eligible to vote");
                    break;
                case 6:
                    System.out.print("Enter year: ");
                    int year = sc.nextInt();
                    if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))
                        System.out.println("Leap year");
                    else System.out.println("Not a leap year");
                    break;
                case 7:
                    System.out.print("Enter an alphabet: ");
                    char ch = sc.next().toLowerCase().charAt(0);
                    if (ch < 'a' || ch > 'z') System.out.println("Not an alphabet");
                    else if ("aeiou".indexOf(ch) >= 0) System.out.println("Vowel");
                    else System.out.println("Consonant");
                    break;
                case 8:
                    System.out.print("Enter marks: ");
                    int marks = sc.nextInt();
                    System.out.println(marks >= 35 ? "Pass" : "Fail");
                    break;
                case 9:
                    System.out.print("Enter marks (0-100): ");
                    marks = sc.nextInt();
                    if (marks < 0 || marks > 100) System.out.println("Invalid marks");
                    else if (marks >= 90) System.out.println("Grade A");
                    else if (marks >= 75) System.out.println("Grade B");
                    else if (marks >= 60) System.out.println("Grade C");
                    else if (marks >= 35) System.out.println("Grade D");
                    else System.out.println("Fail");
                    break;
                case 10:
                    System.out.print("Enter number: ");
                    n = sc.nextInt();
                    System.out.println(n % 5 == 0 && n % 11 == 0
                            ? "Divisible by both 5 and 11" : "Not divisible by both 5 and 11");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
