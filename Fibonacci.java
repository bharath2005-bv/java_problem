import java.util.*;


public class Fibonacci {
    public static void main(String[] args) {
        
        int a = 0;
        int b = 1;

        /*for ( int i = 1 ; i <= 10 ; i++)
        { 
            System.out.println(a + "");
            int c = a + b;
        a=b;
        b=c;
        }*/


        int i=1;
        while(i<=5)
        {
             i++;
            System.out.print(a+" ");
            int c =a+b;
            a=b;
            b=c;
        }
        
    }
    
}
