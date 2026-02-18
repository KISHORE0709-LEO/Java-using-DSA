public class Main{
    static void main(String[] args) {
        int[] arr= {1,2,3,4,5};
        int target = 3;
//        boolean ans = linearSearch(arr, target);
//        boolean ans = linearSearch2(arr, target);
//        int ans = linearSearch3(arr, target);
        int ans = linearSearch4(arr, target);
        System.out.println(ans);
    }
    static boolean linearSearch(int[] arr, int target){
        if(arr.length == 0){
            return false;
        }
        for(int index=0; index<arr.length; index++){
            if (arr[index] == target){
                return true;
            }
        }
        return false;
    }
    static boolean linearSearch2(int[] arr, int target){
        if(arr.length == 0){
            return false;
        }

        // Enhanced for loop
        for(int element : arr){
            if (element == target){
                return true;
            }
        }
        return false;
    }

    static int linearSearch3(int[] arr, int target){
        if(arr.length == 0){
            return -1;
        }

        // Enhanced for loop
        for(int element : arr){
            if (element == target){
                return element;
            }
        }
        return Integer.MAX_VALUE;
    }

    static int linearSearch4(int[] arr, int target){
        if(arr.length == 0){
            return -1;
        }
        for(int index=0; index<arr.length; index++){
            if (arr[index] == target){
                return index;
            }
        }
        return -1;
    }

}