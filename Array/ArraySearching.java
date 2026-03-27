package Array;

import java.util.Scanner;

public class ArraySearching {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number you want to search: ");
        int n = sc.nextInt();

        int[] arr = {2,6,4,8,9,4,97,87,37,94};
        boolean isFound = isFound(arr,n);
        if(isFound){
            System.out.println("Array is found");
        }else{
            System.out.println("Array is not found");
        }


    }

    public static boolean isFound(int[] arr, int num){
        int index=0;
        while(index < arr.length){
            if(arr[index] == num){
                return true;
            }
            index++;
        }
        return false;
    }
}
