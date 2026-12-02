import java.util.*;
public class 59_MaximumSubarraySum {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Array size: ");int n=sc.nextInt();long best=Long.MIN_VALUE,cur=0;
  for(int i=0;i<n;i++){int x=sc.nextInt();cur=Math.max(x,cur+x);best=Math.max(best,cur);}System.out.println("Maximum subarray sum: "+best);
 }
}
