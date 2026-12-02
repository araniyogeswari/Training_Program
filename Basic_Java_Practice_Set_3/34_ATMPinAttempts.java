import java.util.*;
public class 34_ATMPinAttempts {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); int correct=1234;
  for(int i=1;i<=3;i++){System.out.print("Enter PIN: ");int pin=sc.nextInt();if(pin==correct){System.out.println("Access granted");return;}System.out.println("Incorrect PIN");}
  System.out.println("Card blocked");
 }
}
