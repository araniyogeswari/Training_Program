import java.util.*;
public class 60_LongestTargetSubarray {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Array size: ");int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();
  System.out.print("Target sum: ");long target=sc.nextLong();Map<Long,Integer> first=new HashMap<>();first.put(0L,-1);long sum=0;int best=0,end=-1;
  for(int i=0;i<n;i++){sum+=a[i];if(first.containsKey(sum-target)){int len=i-first.get(sum-target);if(len>best){best=len;end=i;}}first.putIfAbsent(sum,i);}
  if(best==0)System.out.println("No matching subarray");else{System.out.println("Longest length: "+best);for(int i=end-best+1;i<=end;i++)System.out.print(a[i]+" ");}
 }
}
