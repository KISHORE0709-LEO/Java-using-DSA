import java.util.Scanner;

public class Switch_Example {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter a fruit's name = ");
        String fruit = in.next();

        switch (fruit){
            case "apple":
                System.out.println("A sweet red fruit");
                break;

            case "mango":
                System.out.println("King of fruits");
                break;

            case "orange":
                System.out.println("Round fruit");
                break;

            case "grapes":
                System.out.println("A small fruit");
                break;

            default:
                System.out.println("Please enter a valid fruit");
        }

    }
}