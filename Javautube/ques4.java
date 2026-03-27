// package Javautube;

import java.util.Scanner;

public class ques4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any three number");
        int a = sc.nextInt();
        System.out.println("Enter any three number");
        int b = sc.nextInt();
        System.out.println("Enter any three number");
        int c = sc.nextInt();

        if(a>b && c < a){
            System.out.println("Greatest number is "+a);
        }else if(b>a && c < b){
            System.out.println("Greatest number is "+b);
        }else if(c > a && b < c){
            System.out.println("Greatest number is "+c);
        }

        
    }
}
