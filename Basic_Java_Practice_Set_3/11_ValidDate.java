import java.util.*;
public class 11_ValidDate {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Day month year: "); int d=sc.nextInt(),m=sc.nextInt(),y=sc.nextInt();
  try { java.time.LocalDate.of(y,m,d); System.out.println("Valid date"); }
  catch(Exception e){System.out.println("Invalid date");}
 }
}
