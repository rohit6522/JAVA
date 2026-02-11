package Javautube;

import java.util.Scanner;
public class ques3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter a number: ");
        int a = sc.nextInt();
        System.out.println("Enter b number: ");
        int b = sc.nextInt();
        System.out.println("Enter b number: ");
        int c = sc.nextInt();

        double interest = (a*b*c)/100;

        System.out.println("Simple: "+interest);


        
    }
}
