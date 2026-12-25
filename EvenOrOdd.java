package Week1;
import java.util.*;

public class EvenOrOdd {

	public static void main(String[] args) {

 
        Scanner sc = new Scanner(System.in);

        int a;

        System.out.println("Enter a number:");
        a = sc.nextInt();

        if (a % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");

        if (a > 0)
            System.out.println("Positive");
        else if (a < 0)
            System.out.println("Negative");
        else
            System.out.println("Zero");
    }



	}


