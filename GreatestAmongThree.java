package program1;

public class GreatestAmongThree {

	public static void main(String[] args) {
		
		int a,b,c;
		a=8;
		b=11;
		c=20;
		
		if(a>b)
		{
			if(a>c)
				System.out.println("Greatest = "+a);
			else
				System.out.println("Greatest = "+c);
		}
		else 
		{ 
			if(b>c)
		        System.out.println("Greatest = "+b);
			else
				System.out.println("Greatest = "+c);
		  
	    }
	}
}
