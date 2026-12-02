import java.util.*;
public class 45_NextPalindrome {
 static boolean pal(long n){long x=n,r=0;while(x>0){r=r*10+x%10;x/=10;}return r==n;}
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Number: ");long n=sc.nextLong()+1;
  while(!pal(n))n++;System.out.println("Next palindrome: "+n);
 }
}
