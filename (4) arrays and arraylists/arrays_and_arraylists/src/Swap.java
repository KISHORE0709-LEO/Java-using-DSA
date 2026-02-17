import java.util.Arrays;

import static java.util.Collections.swap;

public class Swap {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,56,67};
        System.out.println(Arrays.toString(arr));

        swap(arr,1,2);
        System.out.println(Arrays.toString(arr));
    }

    static void swap(int[] arr, int index1, int index2) {
        int temp = index1;
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}
