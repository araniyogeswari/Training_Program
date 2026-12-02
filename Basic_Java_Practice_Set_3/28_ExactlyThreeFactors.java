import java.util.*;
public class 28_ExactlyThreeFactors {
 static boolean prime(int n){if(n<2)return false;for(int i=2;i*i<=n;i++)if(n%i==0)return false;return true;}
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("N: "); int n=sc.nextInt();
  for(int i=2;i*i<=n;i++)if(i*i<=n&&prime(i))System.out.print((i*i)+" ");
 }
}
