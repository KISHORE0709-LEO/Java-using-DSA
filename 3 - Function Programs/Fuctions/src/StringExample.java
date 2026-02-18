package src;

import javax.xml.transform.Source;
import java.util.Scanner;
public class StringExample {
    static void main(String[] args) {
//        String message = greeting();
//        System.out.println(message);
//        System.out.println("I am Fine!");
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your name : ");
        String name = in.next();
        String personalized = myGreet(name);
        System.out.println(personalized);
    }

    static String myGreet(String name) {
        String comment = "Hello " + name + "!";
        return comment;
    }

    static String greeting(){
        String greeting = "How are you?";
        return greeting;
    }
}
