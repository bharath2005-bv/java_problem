import java.util.*;

class students{

    String name ;
    int age;

    // constructor
    students(){

        name = "Bharath";
        age = 22 ;
    }

    void display ()
    {
        System.out.println("Name  :" + name);
           System.out.println("Age:" + age);

    }


}

public class demo{
    public static void main(String[] args) {
        
        students s1 = new students ();

        s1.display();
    }

}
