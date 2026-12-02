import java.util.*;
public class 24_FoodOrder {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in); System.out.println("1.Idli ₹30 2.Dosa ₹50 3.Meals ₹100"); int ch=sc.nextInt();
  System.out.print("Quantity: "); int q=sc.nextInt(); int price;
  switch(ch){case 1:price=30;break;case 2:price=50;break;case 3:price=100;break;default:System.out.println("Invalid item");return;}
  System.out.println("Bill: ₹"+(price*q));
 }
}
