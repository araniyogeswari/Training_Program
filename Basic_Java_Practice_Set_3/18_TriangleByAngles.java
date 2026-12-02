import java.util.*;
public class 18_TriangleByAngles {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Enter three angles: "); int a=sc.nextInt(),b=sc.nextInt(),c=sc.nextInt();
  if(a<=0||b<=0||c<=0||a+b+c!=180)System.out.println("Invalid triangle");
  else if(a==90||b==90||c==90)System.out.println("Right-angled triangle");
  else if(a>90||b>90||c>90)System.out.println("Obtuse-angled triangle"); else System.out.println("Acute-angled triangle");
 }
}
