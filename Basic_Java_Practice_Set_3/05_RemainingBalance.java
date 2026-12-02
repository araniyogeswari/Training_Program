import java.util.*;
public class 05_RemainingBalance {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.print("Available money: "); double money=sc.nextDouble();
  System.out.print("Number of products: "); int n=sc.nextInt(); double total=0;
  for(int i=1;i<=n;i++){System.out.print("Price of product "+i+": "); total+=sc.nextDouble();}
  System.out.printf("Remaining balance: %.2f%n",money-total);
 }
}
