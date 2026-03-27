package challenge2839;

import java.util.Scanner;

class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        boolean isArmstrong = armstrong(num);
        if(isArmstrong){
            System.out.println("Armstrong");
        }else{
            System.out.println("Not Armstrong");
        }
    }

    public static boolean  armstrong(int num){
        int noOfDigit = totalDigit(num);
        System.out.println("Number of digit: "+noOfDigit);
        int finalDigit=0;
        int numCopy=num;
        while(num > 0){
            int lastDigit = num % 10;
            num /= 10;
            finalDigit += pow(lastDigit, noOfDigit);
        }
        System.out.println("Final number: "+finalDigit);


        return finalDigit == numCopy;
    }

    public static int pow(int num1, int num2){
        int result = num1;
        int i=1;
        while(i<num2){
            result *= num1;
            i++;
        }
        System.out.println("Power of digit: "+num1+" is "+result);
        return result;
    }
    
    public static int  totalDigit(int num){
        int digit=0;
        while(num>0){
            digit++;
            num/=10;

        }
        return digit;
    }
}
