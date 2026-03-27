package problems;
import  java.util.Scanner;

public class sumOfDigit{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum=0;
        while(n!=0){
            int rem = n%10;
            sum=sum+rem;
            n/=10;
        }
        System.out.println("Sum of Digits is :"+sum);

    }
}