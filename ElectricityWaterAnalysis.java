package Week1;
import java.util.*;
public class ElectricityWaterAnalysis {

	public static void main(String[] args) {
		 
        Scanner sc = new Scanner(System.in);

        int a, b;

        System.out.println("Enter electricity consumption:");
        a = sc.nextInt();

        System.out.println("Enter water consumption:");
        b = sc.nextInt();

        if (a < 100 && b < 5000)
            System.out.println("Low Consumption");
        else if ((a >= 100 && a <= 300) || (b >= 5000 && b <= 10000))
            System.out.println("Moderate Consumption");
        else
            System.out.println("High Consumption");
    }


	}


