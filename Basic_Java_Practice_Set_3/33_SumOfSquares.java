import java.util.*;
public class 33_SumOfSquares {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("N: "); int n=sc.nextInt(); long sum=0;
  for(int i=1;i<=n;i++)sum+=(long)i*i;
  System.out.println("Sum: "+sum);
 }
}
