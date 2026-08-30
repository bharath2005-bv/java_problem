import java.util.*;

// class
class student {

    String name;
    int age;

    void display() {

        System.out.println("Name : " + name);
        System.out.println("Age : " + age);

    }
}

public class main {
    public static void main (String[] args) {
        
        //object
        student s1 = new student ();

        s1.name =  " Bharath";
        s1. age = 22 ;

        s1.display ();

    }
}