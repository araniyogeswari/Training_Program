import java.util.*;
public class 35_NumberInWords {
 static String[] w={"Zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.print("Number: ");long n=sc.nextLong();
  if(n==0){System.out.println("Zero");return;}if(n<0){System.out.print("Minus ");n=-n;}
  long div=1;while(n/div>=10)div*=10;
  while(div>0){System.out.print(w[(int)(n/div)]+" ");n%=div;div/=10;}
 }
}
