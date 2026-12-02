import java.util.*;
public class 58_EvenIndexSmaller {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Array size: ");int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();
  Arrays.sort(a);for(int i=0;i<n-1;i+=2){int t=a[i];a[i]=a[i+1];a[i+1]=t;}System.out.println(Arrays.toString(a));
 }
}
