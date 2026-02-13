import java.util.Scanner;
public class For_loop{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        for (int i=0; i <= num; i++){
            System.out.println(i);
        }
    }
}