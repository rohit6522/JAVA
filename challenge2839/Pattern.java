package challenge2839;

import java.util.Scanner;

class Pattern {
    public static void main(String[] args) {
         Scanner sc = new  Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        RightTriangle(num);
        OpositeRightTriangle(num);
    }

    public static void OpositeRightTriangle(int num){
        int rows = num;
        while(rows > 0){
            System.out.print("*");
            int i=0;
            while(i < rows){
                System.out.print(" *");
                i++;

            }
            System.out.println();
            rows--; 
        }
    }


    public static void RightTriangle(int num){
        int rows = 0;
        while(rows < num){
            System.out.print("*");
            int i=0;
            while(i < rows){
                System.out.print(" *");
                i++;

            }
            System.out.println();
            rows++; 
        }
    }
}
