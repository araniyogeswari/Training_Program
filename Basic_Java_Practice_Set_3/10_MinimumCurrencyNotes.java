import java.util.*;
public class 10_MinimumCurrencyNotes {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); int[] notes={500,200,100,50,20,10,5,2,1};
  System.out.print("Enter amount: "); int amount=sc.nextInt();
  for(int n:notes){int count=amount/n;if(count>0)System.out.println("₹"+n+": "+count);amount%=n;}
 }
}
