import java.util.*;


public class largest {

    public static void main(String[] args) {
        
       /*  int a = 30;
        int b=70;
        int c=59;
        int d=80;
        int e=90;

        int max = Math.max(a,Math.max(b,Math.max(e,Math.max(d,c))));
        em.out.println(max);*/


        
        int a=70;
        int b=59;
        int c=80;

        if(a>b && a>c) {
            System.out.println(a);
        }
        else if (b>a && b>c) 
        {
            System.out.println(b);
        }
        else
        {
            System.out.println(c);
        }



    }
    
}
