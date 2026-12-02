import java.util.*;
public class 40_PronicNumber {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Number: ");int n=sc.nextInt();boolean ok=false;
  for(int i=0;i*(i+1)<=n;i++)if(i*(i+1)==n)ok=true;
  System.out.println(ok?"Pronic number":"Not a pronic number");
 }
}
