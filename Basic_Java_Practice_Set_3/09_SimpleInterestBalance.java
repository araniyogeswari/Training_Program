import java.util.*;
public class 09_SimpleInterestBalance {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.print("Principal, annual rate, years: "); double p=sc.nextDouble(),r=sc.nextDouble(),y=sc.nextDouble();
  double interest=p*r*y/100; System.out.printf("Interest: %.2f%nFinal balance: %.2f%n",interest,p+interest);
 }
}
