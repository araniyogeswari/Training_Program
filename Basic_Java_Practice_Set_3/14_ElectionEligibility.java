import java.util.*;
public class 14_ElectionEligibility {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Age: "); int age=sc.nextInt();
  System.out.println(age>=18?"Eligible to vote":"Not eligible to vote");
  System.out.println(age>=25?"Eligible to contest":"Not eligible to contest");
 }
}
