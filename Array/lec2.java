package array;

import java.util.*;
public class lec2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int m = sc.nextInt();
        int arr[] = new int[m];

        for(int i=0;i<m;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(Arrays.toString(arr));
        // int i,j;
        System.out.print("Reverse array is: ");

        for(int i=0,j=m-1;i<=j;i++,j--){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        System.out.println(Arrays.toString(arr));
        
    }
}
