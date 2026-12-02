import java.util.*;
public class 06_PriceIncrease {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.print("Old price and new price: "); double old=sc.nextDouble(), now=sc.nextDouble();
  if(old<=0) System.out.println("Old price must be positive.");
  else System.out.printf("Percentage increase: %.2f%%%n",(now-old)/old*100);
 }
}
