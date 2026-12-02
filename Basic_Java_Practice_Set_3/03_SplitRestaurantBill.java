import java.util.*;
public class 03_SplitRestaurantBill {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.print("Total bill: "); double bill=sc.nextDouble();
  System.out.print("Number of people: "); int n=sc.nextInt();
  if(n<=0) System.out.println("People must be greater than zero.");
  else System.out.printf("Each person pays: %.2f%n",bill/n);
 }
}
