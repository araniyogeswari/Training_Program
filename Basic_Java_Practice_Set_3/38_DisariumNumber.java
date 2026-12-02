import java.util.*;
public class 38_DisariumNumber {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Number: ");int n=sc.nextInt(),x=n,sum=0,d=String.valueOf(n).length();
  while(x>0){int r=x%10;sum+=(int)Math.pow(r,d--);x/=10;}
  System.out.println(sum==n?"Disarium number":"Not a Disarium number");
 }
}
