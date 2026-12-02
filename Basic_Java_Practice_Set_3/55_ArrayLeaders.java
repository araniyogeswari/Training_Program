import java.util.*;
public class 55_ArrayLeaders {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Array size: ");int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();
  int max=Integer.MIN_VALUE;List<Integer> leaders=new ArrayList<>();for(int i=n-1;i>=0;i--)if(a[i]>max){leaders.add(a[i]);max=a[i];}
  Collections.reverse(leaders);System.out.println(leaders);
 }
}
