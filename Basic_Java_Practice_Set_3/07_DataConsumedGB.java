import java.util.*;
public class 07_DataConsumedGB {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.print("Enter MB and KB: "); double mb=sc.nextDouble(),kb=sc.nextDouble();
  System.out.printf("Total data: %.6f GB%n",(mb+kb/1024)/1024);
 }
}
