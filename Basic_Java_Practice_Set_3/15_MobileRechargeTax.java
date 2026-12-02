import java.util.*;
public class 15_MobileRechargeTax {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Plan amount: "); double plan=sc.nextDouble();
  System.out.print("Tax percentage: "); double tax=sc.nextDouble();
  System.out.printf("Final recharge amount: %.2f%n",plan+plan*tax/100);
 }
}
