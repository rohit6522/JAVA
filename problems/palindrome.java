package problems;

import java.util.*;
public class palindrome {

    static boolean isPalindrome(int num) {
        int rem, rev = 0, original;
        original = num;
        while (num != 0) {
            rem = num % 10;
            rev = rev * 10 + rem;
            num /= 10;
        }
        if (original == rev) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        if (isPalindrome(n)) {
            System.out.println("palindrome");
        } else {
            System.out.println("not");

        }

        // int original = n;
        // int rev=0;
        // while (n > 0) {
        //     int rem = n % 10;
        //     rev = rev * 10 + rem;
        //     n /= 10;
        // }
        // if(original==rev){
        //     System.out.println("palindrome");
        // }else{
        //     System.out.print("not");
        // }
    }
}
