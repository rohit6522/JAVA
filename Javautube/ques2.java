package Javautube;

import java.util.Scanner;
public class ques2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a = sc.nextInt();
        System.out.println("Enter b number: ");
        int b = sc.nextInt();

        double area = 0.5*a*b;
        System.out.println("Area of Tria: "+area);
    }
}
