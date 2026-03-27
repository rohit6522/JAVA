package challenge2839;

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        boolean result = Reverse(num);
        if(result){
            System.out.println("Plaindrome");
        }else{
            System.out.println("Not Palindrome");
        }
    }


    public static boolean   Reverse(int num){
        int ori = num;
        int rev = 0;
        while(num != 0){
            int ld = num % 10;
            rev = rev * 10 + ld;
            num /= 10;
        }
        if(rev == ori){
            return true;
        }else{
            return false;
        }
    }
}
