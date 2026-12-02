import java.util.*;
public class 56_MajorityElement {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Array size: ");int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();
  int candidate=0,count=0;for(int x:a){if(count==0)candidate=x;count+=x==candidate?1:-1;}
  count=0;for(int x:a)if(x==candidate)count++;
  System.out.println(count>n/2?"Majority element: "+candidate:"No majority element");
 }
}
