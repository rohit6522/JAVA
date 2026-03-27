package challenge2839;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ur number: ");
        int n = sc.nextInt();
        int sum=0;

        while(n!=0){
            int digit=n%10;
            sum=sum+digit;
            n/=10;
        }

        System.out.println("Sum of Digits are "+sum);
    }
}
