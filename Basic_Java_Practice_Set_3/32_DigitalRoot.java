import java.util.*;
public class 32_DigitalRoot {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Number: "); long n=Math.abs(sc.nextLong());
  while(n>=10){long sum=0;while(n>0){sum+=n%10;n/=10;}n=sum;}
  System.out.println("Digital root: "+n);
 }
}
