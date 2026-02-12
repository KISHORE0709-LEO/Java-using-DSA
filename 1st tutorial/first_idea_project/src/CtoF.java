import java.util.Scanner;

public class CtoF {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the temperature in celsius:");
        float tempC = input.nextInt();
        float tempF = (tempC * 9/5) +32;
        System.out.println("Celsius to Fahrenheit conversion: "+ tempF);
    }
}
