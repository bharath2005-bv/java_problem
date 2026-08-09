import java.util.*;

public class prime {
    public static void main(String[] args) {
        
     /* int a = 7;
        int count =0;

        int i =1;

        while(i<=a)
        {
            if(a%i==0)
                
            count++    ;
            i++;

    }
        if(count == 2)
            System.out.println("prime");
        else
            System.out.println("not prime"); */  


            int a =7;
            int count=0;

            for(int i=1; i<=a;i++)
            {
                if(a%i ==0)
                    count++;
            }
            
            if(count ==2){
                System.out.println("prime");
            }
            else
                System.out.println("Not prime");

    }
    
}
