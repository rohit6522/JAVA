package challenge2839;

import java.util.Scanner;

class SumOfAllOddNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ur number");
        int n=sc.nextInt();

        int sum = SumOfAllOddNo(n);
        System.out.println("Sum of all odd sum "+sum);

    }

    public static int SumOfAllOddNo(int n){
        int sum=0;
        int i=1;
        while(i <= n){
            sum=sum+i;
            i=i+2;
        }
        return sum;
    }
}
