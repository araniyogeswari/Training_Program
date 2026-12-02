import java.util.*;
public class 19_OvertimePayment {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Hours worked: "); double h=sc.nextDouble();
  System.out.print("Overtime rate per hour: "); double rate=sc.nextDouble();
  System.out.printf("Overtime payment: %.2f%n",Math.max(0,h-40)*rate);
 }
}
