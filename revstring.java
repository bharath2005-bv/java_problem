import java.util.*;

public class revstring {
    public static void main(String[] args) {

        String a = "hello";
        String rev ="";

      /* for(int i= a.length()- 1; i>=0; i-- )
        {
            rev = rev + a.charAt(i);
        }
         */  


         int i = a.length() -1 ;
         while(i>=0)
         {
            
         rev = rev + a.charAt(i);
         i--;
         }
        System.out.println(rev);

        
    }
}
