import java.util.*;
public class 02_FuelCost {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.print("Distance (km): "); double d=sc.nextDouble();
  System.out.print("Mileage (km/l): "); double m=sc.nextDouble();
  System.out.print("Fuel price per litre: "); double p=sc.nextDouble();
  if(m<=0) System.out.println("Mileage must be positive.");
  else System.out.printf("Fuel cost: %.2f%n",d/m*p);
 }
}
