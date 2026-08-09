import java.util.*;


public class EvenOrOdd{

    public static void main(String[] args) {
        

/*1 method*/

       /* int a= 10;

        if(a%2 ==0)
            System.out.print("even");
        else
            System.out.print("odd");        

 */


/*2 method */


Scanner sc= new Scanner (System.in);

System.out.println("Enter a number :");

    int a = sc.nextInt();
    /*for(int i=1; i<=a; i++)
    {
        if(i %2==0)
            System.out.println();
        else
            System.out.println(i);
    }*/
        

        int i = 1;        
        while(i<=a)
        {
            i++;

        if(i %2==0)
            System.out.println();
        else
            System.out.println(i);
        }




    }
}