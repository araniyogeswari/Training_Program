import java.util.*;
public class 16_QuadraticRoots {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Enter a, b, c: "); double a=sc.nextDouble(),b=sc.nextDouble(),c=sc.nextDouble();
  if(a==0){System.out.println("Not a quadratic equation");return;}
  double d=b*b-4*a*c;
  if(d>0)System.out.println("Two distinct real roots"); else if(d==0)System.out.println("Two equal real roots"); else System.out.println("Complex roots");
 }
}
