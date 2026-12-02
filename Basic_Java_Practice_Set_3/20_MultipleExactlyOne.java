import java.util.*;
public class 20_MultipleExactlyOne {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Number: "); int n=sc.nextInt();
  boolean a=n%4==0,b=n%6==0;
  System.out.println(a^b?"Multiple of exactly one of 4 and 6":"Not a multiple of exactly one");
 }
}
