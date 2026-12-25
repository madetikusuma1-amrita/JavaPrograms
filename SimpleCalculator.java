package Week1;
import java.util.Scanner;
public class SimpleCalculator {

	public static void main(String[] args) {

 
 
        Scanner sc = new Scanner(System.in);

        int a, b, c;
        char op;

        System.out.println("Enter two numbers:");
        a = sc.nextInt();
        b = sc.nextInt();

        System.out.println("Enter operator (+, -, *, /, %):");
        op = sc.next().charAt(0);

        switch (op) {
            case '+':
                c = a + b;
                System.out.println("Result = " + c);
                break;

            case '-':
                c = a - b;
                System.out.println("Result = " + c);
                break;

            case '*':
                c = a * b;
                System.out.println("Result = " + c);
                break;

            case '/':
                if (b == 0)
                    System.out.println("Division by zero not possible");
                else {
                    c = a / b;
                    System.out.println("Result = " + c);
                }
                break;

            case '%':
                c = a % b;
                System.out.println("Result = " + c);
                break;

            default:
                System.out.println("Invalid operator");
        }
	}

}
