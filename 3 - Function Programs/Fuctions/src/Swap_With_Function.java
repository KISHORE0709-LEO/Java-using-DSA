package src;


public class Swap_With_Function {
    static void main(String[] args) {
        int a = 10;
        int b = 20;
        Swap(a,b);
        System.out.println("Swapp outside the function : a = " + a + " and b = " + b);
    }

    static void Swap(int num1, int num2) {
        int temp = num1;
        num1 =num2;
        num2= temp;
        System.out.println("Swapp inside the function : num1 = " + num1 + " and num2 = " + num2);
        // this change will only be valid in this function scope only.
    }


}
