import java.util.*;
public class 53_AlternatePositiveNegative {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Array size: ");int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();
  int[] p=Arrays.stream(a).filter(x->x>=0).toArray(),q=Arrays.stream(a).filter(x->x<0).toArray();int i=0,j=0,k=0;
  while(i<p.length||j<q.length){if(i<p.length)a[k++]=p[i++];if(j<q.length)a[k++]=q[j++];}
  System.out.println(Arrays.toString(a));
 }
}
