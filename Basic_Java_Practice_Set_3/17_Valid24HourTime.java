import java.util.*;
public class 17_Valid24HourTime {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Hour and minute: "); int h=sc.nextInt(),m=sc.nextInt();
  System.out.println(h>=0&&h<=23&&m>=0&&m<=59?"Valid time":"Invalid time");
 }
}
