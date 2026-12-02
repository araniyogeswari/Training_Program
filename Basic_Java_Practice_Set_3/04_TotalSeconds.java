import java.util.*;
public class 04_TotalSeconds {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.print("Days, hours, minutes: "); long d=sc.nextLong(),h=sc.nextLong(),m=sc.nextLong();
  System.out.println("Total seconds: "+(d*86400+h*3600+m*60));
 }
}
