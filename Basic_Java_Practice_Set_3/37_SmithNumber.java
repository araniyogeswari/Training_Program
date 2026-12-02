import java.util.*;
public class 37_SmithNumber {
 static int sumDigits(int n){int s=0;while(n>0){s+=n%10;n/=10;}return s;}
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Number: ");int n=sc.nextInt(),x=n,sum=0;
  if(n<4){System.out.println("Not Smith");return;}
  for(int p=2;p<=x/p;p++)while(x%p==0){sum+=sumDigits(p);x/=p;}
  if(x>1)sum+=sumDigits(x);
  System.out.println(sum==sumDigits(n)?"Smith number":"Not a Smith number");
 }
}
