package src;

// Armstrong number : 153 = (1)^3 + (5)^3 + (3)^3

import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number = ");
        int n = in.nextInt();
        boolean ans = isArmstrong(n);
        System.out.println(ans);
    }

    static boolean isArmstrong(int n) {
        int original = n;
        int sum = 0;

        while (n > 0){
            int rem = n % 10;
            int cube = rem*rem*rem;
            sum = sum + cube;
            n = n / 10;
        }

        return sum == original;
    }
}
