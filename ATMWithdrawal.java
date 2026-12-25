package Week1;
import java.util.*;
public class ATMWithdrawal {

	public static void main(String[] args) {
		 
        Scanner sc = new Scanner(System.in);
        
        double bal,wit;
        System.out.println("Enter balance=");
        bal=sc.nextDouble();
        System.out.println("Enter withdrawal amount=");
        wit=sc.nextDouble();
        
        
        if(wit>0 && wit%100==0) {
        	if(bal>wit) {
        		bal=bal-wit;
        	    System.out.println("Remaining balance= "+bal);}
            else
        	    	System.out.println("No suffcient balance!");
        	 
        	    }
        else
        	System.out.println("Enter valid amount!");
        	
   
        }
        	
	}


