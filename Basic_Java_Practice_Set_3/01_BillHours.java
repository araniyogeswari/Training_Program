import java.util.*;
public class 01_BillHours {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.print("Login hour and minute: "); int lh=sc.nextInt(), lm=sc.nextInt();
  System.out.print("Logout hour and minute: "); int oh=sc.nextInt(), om=sc.nextInt();
  int start=lh*60+lm, end=oh*60+om; if(end<start) end+=24*60;
  int diff=end-start; System.out.printf("Working time: %d hours %d minutes%n",diff/60,diff%60);
 }
}
