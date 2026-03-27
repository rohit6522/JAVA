package challenge2839;

import java.util.Scanner;

public class FibonacciSer {
     public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.print("Fibonacci Series: ");
        fib(num);
    }

    public static void  fib(int num){
        if(num < 0) return;
        System.out.print("0 ");
        if(num == 0) return;
        System.out.print("1 ");

        int first=0;
        int second =1;
        while(first + second <= num){
            int third = first+second;
            System.out.print(third+" ");
            first = second;
            second = third;
        }

        // return 0;
    }
}
