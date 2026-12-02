import java.util.*;
public class 39_KeithNumber {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Number: ");int n=sc.nextInt();
  String s=String.valueOf(n);int k=s.length();int[] a=new int[k];for(int i=0;i<k;i++)a[i]=s.charAt(i)-'0';
  int sum=0;while(sum<n){sum=0;for(int v:a)sum+=v;if(sum==n)break;for(int i=0;i<k-1;i++)a[i]=a[i+1];a[k-1]=sum;}
  System.out.println(sum==n?"Keith number":"Not a Keith number");
 }
}
