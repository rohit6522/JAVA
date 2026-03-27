package array;

import java.util.Scanner;

public class lec1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number of row: ");
        int m = sc.nextInt();

        System.out.print("Enter a number of colum: ");
        int n = sc.nextInt();

        int arr[][] = new int[m][n];

        for(int i=0;i<m;i++)
        for(int j=0;j<n;j++)
        arr[i][j] = sc.nextInt();

        System.out.println("The Array is: ");

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        
    }

}
