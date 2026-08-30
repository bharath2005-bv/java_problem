import java.util.*;

class students {

    String name;    // instance variable
    int age;

    // Constructor
    students(String name, int age)   // parameter
    {
        this.name = name;
        this.age = age;
    }

    // Method
    void display() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
}

public class demo1 {

    public static void main(String[] args) {

        // Creating object
        students s1 = new students("Bharath", 22);

        // Calling method
        s1.display();
    }
}