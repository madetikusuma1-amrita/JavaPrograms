package Week1;
import java.util.*;
public class ShoppingDiscountCalculator {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);
		  
		  double purchase, dis, bill, per;
		  System.out.println("Enter purchase amount : ");
		  purchase=sc.nextDouble();
		  
		  if ( purchase<1000 )
			  per = 0;
		  else if ( purchase<5000 )
			  per = 5;
		  else if ( purchase<10000)
			  per = 10;
		  else
			  per = 15;
		  
		  dis=purchase*(per/100);
		  bill=purchase-dis;
		  
		  System.out.println("Final Bill = " +bill);

	}

}
