import java.util.*;
public class 08_AttendancePercentage {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.print("Classes attended and conducted: "); double a=sc.nextDouble(),c=sc.nextDouble();
  if(c<=0) System.out.println("Conducted classes must be positive.");
  else System.out.printf("Attendance: %.2f%%%n",a/c*100);
 }
}
