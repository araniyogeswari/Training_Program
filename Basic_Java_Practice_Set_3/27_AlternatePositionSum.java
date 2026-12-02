import java.util.*;
public class 27_AlternatePositionSum {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("N: "); int n=sc.nextInt(),sum=0;
  for(int i=1;i<=n;i+=2)sum+=i;
  System.out.println("Sum of positions 1,3,5...: "+sum);
 }
}
