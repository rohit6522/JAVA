package challenge4050;

import java.util.Scanner;

public class MaxAndMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = ArrayUtility.inputArray();

        int max = maximum(arr);
        System.out.println("Maximum number in the array is: "+max);

        int min = minimum(arr);
        System.out.println("Minimum number in this array is "+ min);


    }

    public static int maximum(int[] arr){
        if(arr.length == 0){
            return  Integer.MIN_VALUE;
        }
        
        int max = arr[0];
        int i=1;
        while(i < arr.length){
            if(max < arr[i]){
                max = arr[i];
            }
            i++;
        }
        return max;
    }

    public static int minimum(int[] arr){
        int min = Integer.MAX_VALUE;

        int i=1;
        while(i < arr.length){
            if(min > arr[i]){
                min = arr[i];
            }
            i++;
        }
        return min;


    }
}
