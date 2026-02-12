import java.util.Scanner;

public class Reverse_number {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number = ");
        int number = in.nextInt();
        int answer = 0;
        int n = number;

        while(number > 0){
            int remainder = number % 10;
            number = number / 10;
            answer = answer * 10 + remainder;
        }

        System.out.println("Reverse of "+ n + " is " + answer);
    }
}
