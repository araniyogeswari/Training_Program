import java.util.*;
public class 43_CircularPrime {
 static boolean prime(int n){if(n<2)return false;for(int i=2;i*i<=n;i++)if(n%i==0)return false;return true;}
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Number: ");int n=sc.nextInt(),x=n,p=1;while(p<=n/10)p*=10;
  boolean ok=true;do{if(!prime(x))ok=false;x=(x%10)*p+x/10;}while(x!=n);
  System.out.println(ok?"Circular prime":"Not a circular prime");
 }
}
