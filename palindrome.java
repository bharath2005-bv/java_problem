import java. util.*;

public class palindrome {
    public static void main(String[] args) {
        



        /*palindrome */

        String a= "appa";
        String rev = "";

        

        /*for ( int i = a.length()-1 ; i>=0;i-- )
            {
                rev = rev + a.charAt(i);
            }
                */


            
            int i = a.length() - 1;

            while(i>=0)
            {
                rev = rev + a.charAt(i);
                i--;
            }

            if (rev.equals(a))
                 System.out.println("palindrome");
            else
                System.out.println("not palindrome");
           
            






                                              /*numbers palindrome */

        /*int n = 121;
        int rev= 0;

        for (; n > 0; n = n / 10) {
            int r = n % 10;
            rev = rev * 10 + r;
        }

          while(n>0)
            {
                int r = n% 10;
                rev =rev * + r;
                n=n / 10;
            }

        if (n == rev)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome"); 
        */
        



        




   }
}          