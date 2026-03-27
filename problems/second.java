package problems;

import  java.util.Scanner;

class second{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: -");
        int n = sc.nextInt();

        System.out.print("Enter a Number: -");
        int m = sc.nextInt();

        System.out.print("Before swap "+n);
        System.out.print("\nBefore swap"+m);

        m=n+m;

        n=m-n;
        m=m-n;

        System.out.print("\nAfter swap "+n);
        System.out.print("\nAfter swap"+m);
        // System.out.print("\nSquare is "+cube);

    }
}



// int x;
// x=n;
// n=m;
// m=x;