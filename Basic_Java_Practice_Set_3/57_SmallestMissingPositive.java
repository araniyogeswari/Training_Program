import java.util.*;
public class 57_SmallestMissingPositive {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);System.out.print("Array size: ");int n=sc.nextInt();Set<Integer>s=new HashSet<>();for(int i=0;i<n;i++)s.add(sc.nextInt());
  int x=1;while(s.contains(x))x++;System.out.println("Smallest missing positive: "+x);
 }
}
