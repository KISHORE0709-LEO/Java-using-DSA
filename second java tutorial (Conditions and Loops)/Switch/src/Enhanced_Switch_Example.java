import java.util.Scanner;

public class Enhanced_Switch_Example {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter a fruit's name = ");
        String fruit = in.next();

        switch (fruit) {         // alt + enter and replace with enhanced switch statement
            case "apple" -> System.out.println("A sweet red fruit");
            case "mango" -> System.out.println("King of fruits");
            case "orange" -> System.out.println("Round fruit");
            case "grapes" -> System.out.println("A small fruit");
            default -> System.out.println("Please enter a valid fruit");
        }

    }
}