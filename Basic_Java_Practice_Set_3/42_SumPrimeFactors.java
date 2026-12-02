import java.util.*;
public class 42_SumPrimeFactors {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Number: ");int n=sc.nextInt(),x=n,sum=0;
  for(int p=2;p<=x/p;p++)while(x%p==0){sum+=p;x/=p;}
  if(x>1)sum+=x;System.out.println("Sum of prime factors (with repetition): "+sum);
 }
}
