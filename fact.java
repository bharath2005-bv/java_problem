import java.util.*;

public class fact {
    public static void main(String[] args) {
        

    /*     int a = 5; */

    Scanner sc = new Scanner (System.in);

        int a = sc.nextInt();

        int fact =1;

        for (int i =1; i <=a; i++)

            fact = fact*i;

            System.out.print(fact);
    }
    
}
