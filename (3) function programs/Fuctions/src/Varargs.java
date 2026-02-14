package src;

import java.util.Arrays;

public class Varargs {

    public static void main(String[] args) {
        multiple(2, 3, "Kunal", "Rahul", "Kishore");
        fun();
        //demo(); // error
    }
    static void demo(int ...v) {
        System.out.println(Arrays.toString(v));
    }

    static void demo(String ...v) {
        System.out.println(Arrays.toString(v));
    }

    static void fun(int ...v) {
        System.out.println(Arrays.toString(v));
    }

    static void multiple(int a, int b, String... v) {

        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);

        System.out.println("Strings passed:");
        for (String name : v) {
            System.out.println(name);
        }

        // OR you can directly print array
        System.out.println("Using Arrays.toString(): " + Arrays.toString(v));
    }
}

