import java.util.*;

public class linearsearch {

    public static void main(String[] args) {

       /*  int[] arr = { 10, 20, 30, 40 };

        int key = 50;
        int temp = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key){
                System.out.println("found");
            temp = temp + 1;
            }
        }
        if (temp == 0)
            System.out.println("not found");
*/





  /* string */

            String[] arr= {"Bharath","jes","mad"};
            String key="sara";
            int temp=0;

            for(int i= 0 ; i<arr.length;i++)
            {
                if(arr[i]==key){

                    System.out.println("found");
                    temp=temp+1;

                }
            }
            if(temp==0)
            {
                System.out.print("not found");
            }


}}