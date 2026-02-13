import java.util.Scanner;

public class Counting_Occurrence {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int count = 0;

        int first_number = in.nextInt();
        int second_number = in.nextInt();
        int Fn = first_number;

        while(first_number > 0){
            int rem = first_number % 10;
            if(rem == second_number){
                count++;
            }
            first_number = first_number / 10;
        }

        System.out.println("Number of times " + second_number + " appeared in " + Fn + " is " + count);
    }
}
