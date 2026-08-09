import java.util.*;

public class sort {
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int arr [] = sc.nextInt();

        Arrays.sort(arr);


        for(int n:arr)
        System.out.println(n + " ");


    }
}
