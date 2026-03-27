package challenge2839;

import java.util.Scanner;

class ReverseDigit {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = digit(num);
        System.out.println("reverse number is :"+result);
    }

    public static int digit(int num){

        int rev = 0;
        while(num > 0){
            int ld = num % 10;
            rev = rev *10 + ld;
            num/=10;
        }
        return rev;
    }
}
