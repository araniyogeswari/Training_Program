import java.util.*;
public class 12_DivisibleBy3Or7 {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Number: "); int n=sc.nextInt();
  boolean a=n%3==0,b=n%7==0;
  if(a&&b)System.out.println("Divisible by both 3 and 7"); else if(a)System.out.println("Divisible by 3 only"); else if(b)System.out.println("Divisible by 7 only"); else System.out.println("Divisible by neither");
 }
}
