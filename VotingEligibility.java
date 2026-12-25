package Week1;
import java.util.*;
public class VotingEligibility {

	public static void main(String[] args) {

 
        Scanner sc = new Scanner(System.in);

        int age;

        System.out.println("Enter age:");
        age = sc.nextInt();

        if (age >= 18 )
            System.out.println("Eligible to vote and Eligible for driving license");
        else
            System.out.println("Not eligible to vote and for driving license");

        if (age >= 60)
            System.out.println("Senior Citizen");
        else
            System.out.println("Not a Senior Citizen");
    }


	}


