import java.util.*;
public class 36_KaprekarNumber {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Number: ");long n=sc.nextLong();
  if(n<1){System.out.println("Not Kaprekar");return;}
  int digits=String.valueOf(n).length();long sq=n*n,div=(long)Math.pow(10,digits);
  long left=sq/div,right=sq%div;
  System.out.println(right>0&&left+right==n?"Kaprekar number":"Not a Kaprekar number");
 }
}
