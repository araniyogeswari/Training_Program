import java.util.*;
public class 29_FactorialTrailingZeros {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("N: "); long n=sc.nextLong(),count=0;
  for(long p=5;p<=n;p*=5)count+=n/p;
  System.out.println("Trailing zeros: "+count);
 }
}
