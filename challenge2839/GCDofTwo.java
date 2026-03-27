package challenge2839;

import java.util.Scanner;

class GCDofTwo{
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        System.out.println("Enter first number: ");
        int n = sc.nextInt();
        System.out.println("Enter second number: ");
        int m = sc.nextInt();

        int result = gcd(n,m);
        System.out.println("GCD of two number is: "+result);

    }

    public  static int gcd(int a, int b){
        int gcd = 1;
        int i=2;
        int least = least(a,b);
        while(i<=least){
            if(a % i == 0 && b % i == 0){
                gcd = i;
            }
            i++;
            // 26010035  13052
        }
        return gcd;

    }

    public static int least(int a,int b){
        if(a<b){
            return a;
        }else{
            return b;
        }
    }
}
