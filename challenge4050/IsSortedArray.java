package challenge4050;

import java.util.Scanner;

public class IsSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = ArrayUtility.inputArray();

        boolean increasing = isIncreasing(arr);
        boolean decreasing = isDecreasing(arr);

        if(increasing || decreasing){
            System.out.println("Your array is sorted");
        }else{
            System.out.println("Your array is not sorted");
        }

    }

    public static boolean  isIncreasing(int[] arr){
        int i=1;
        while(i < arr.length){
            if(arr[i] < arr[i-1]){
                return false;
            }
            i++;
        }

        return true;
    }

    public static boolean  isDecreasing(int[] arr){
       int i=1;
        while(i < arr.length){
            if(arr[i] > arr[i-1]){
                return false;
            }
            i++;
        }

        return true;
    }


}
