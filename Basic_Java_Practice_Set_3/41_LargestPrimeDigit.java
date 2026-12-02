import java.util.*;
public class 41_LargestPrimeDigit {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Number: ");long n=Math.abs(sc.nextLong());int best=-1;
  while(n>0){int d=(int)(n%10);if(d==2||d==3||d==5||d==7)best=Math.max(best,d);n/=10;}
  System.out.println(best==-1?"No prime digit":"Largest prime digit: "+best);
 }
}
