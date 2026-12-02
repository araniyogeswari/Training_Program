import java.util.*;
public class 51_LongestIncreasingSequence {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Array size: ");int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();
  int best=0,start=0,cur=0;for(int i=0;i<n;i++){if(i==0||a[i]>a[i-1])cur++;else cur=1;if(cur>best){best=cur;start=i-best+1;}}
  System.out.println("Length: "+best);for(int i=start;i<start+best;i++)System.out.print(a[i]+" ");
 }
}
