package challenge2839;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ur number: ");
        int n = sc.nextInt();
        int facto = Factorial(n);
        System.out.println("Factorial of a number is "+facto);
    }

    public static int Factorial(int num){
        int fact = 1;

        if(num <2){
            return 1;
        }
        for(int i=2;i<=num;i++){
            fact*=i;
        }
        return fact;
    }
}
