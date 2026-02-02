import java.util.Scanner;

public class Largest2 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        int max = 0;

        if (a > b){
            max = a;
        }else{
            max = b;
        }

        if (c > max){
            max = c;
        }

        System.out.println("Maximum among the three numbers are = " + max);
    }
}
