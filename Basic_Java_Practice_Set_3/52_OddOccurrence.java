import java.util.*;
public class 52_OddOccurrence {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Array size: ");int n=sc.nextInt(),x=0;for(int i=0;i<n;i++)x^=sc.nextInt();
  System.out.println("Odd occurrence element: "+x);
 }
}
