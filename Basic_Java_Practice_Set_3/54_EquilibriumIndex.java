import java.util.*;
public class 54_EquilibriumIndex {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Array size: ");int n=sc.nextInt();int[] a=new int[n];long total=0;for(int i=0;i<n;i++){a[i]=sc.nextInt();total+=a[i];}
  long left=0;boolean found=false;for(int i=0;i<n;i++){total-=a[i];if(left==total){System.out.println("Equilibrium index: "+i);found=true;}left+=a[i];}if(!found)System.out.println("No equilibrium index");
 }
}
