import java.util.*;
public class 23_StudentResultMenu {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Enter marks in 3 subjects: "); double a=sc.nextDouble(),b=sc.nextDouble(),c=sc.nextDouble();
  double total=a+b+c,avg=total/3;
  System.out.println("1.Total 2.Average 3.Grade"); int ch=sc.nextInt();
  switch(ch){case 1:System.out.println("Total: "+total);break;case 2:System.out.println("Average: "+avg);break;case 3:System.out.println("Grade: "+(avg>=90?"A":avg>=75?"B":avg>=60?"C":avg>=40?"D":"F"));break;default:System.out.println("Invalid choice");}
 }
}
