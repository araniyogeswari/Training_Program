import java.util.*;
public class 22_TrafficSignal {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Signal (RED/YELLOW/GREEN): "); String s=sc.next().toUpperCase();
  switch(s){case "RED":System.out.println("Stop");break;case "YELLOW":System.out.println("Wait");break;case "GREEN":System.out.println("Go");break;default:System.out.println("Invalid signal");}
 }
}
