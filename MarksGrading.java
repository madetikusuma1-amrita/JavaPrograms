package Week1;
import java.util.Scanner;

public class MarksGrading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m1, m2, m3, m4, m5, total;
        float per;

        System.out.println("Enter five subject marks:");
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
        m4 = sc.nextInt();
        m5 = sc.nextInt();

        per = (m1 + m2 + m3 + m4 + m5)/5.0f;
        System.out.println("Percentage = " + per);

        if (per >= 90)
            System.out.println("Grade A");
        else if (per >= 80)
            System.out.println("Grade B");
        else if (per >= 70)
            System.out.println("Grade C");
        else if (per >= 60)
            System.out.println("Grade D");
        else if (per >= 50)
            System.out.println("Grade E");
        else
            System.out.println("Fail");
    }
}
