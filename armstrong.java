import java.util.Scanner;

public class armstrong{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        int a = sc.nextInt();

        int sum =0;

        

        /*for( int n=a; n>0; n=n/10)
        {
            int r = n%10;
            
            sum= sum + r*r*r;

        }*/

          /*  
          int n=a;
          
          while(n>0)
            {
              
                int r=n%10;
                sum=sum+ r*r*r;
                n=n/10;
            }*/


        if( sum ==a)
            System.out.print("Armstrong");

        else
            System.out.print("Not Armstrong");
 
    
    }
}