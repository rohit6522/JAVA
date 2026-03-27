package problems;

import java.util.Scanner;

public class fibonacci {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int first=0;
        int second = 1;
        System.out.println(first+" ");
        System.out.println(second+" ");
        int f = first+second;
        while(f<=n){
            System.out.println(f+" ");
            first=second;
            second=f;
            f=first+second;
        }
    }
}
