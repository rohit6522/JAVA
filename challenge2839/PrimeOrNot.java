package challenge2839;
import java.util.Scanner;

 class PrimeOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean result = check(n);
        
        if(result){
            System.out.println("Prime");
        }else{
            System.out.println("Not Prime");
        }
    }

    public static boolean  check(int x){
        int i=2;
        while(i<x){
            if(x % i == 0){
                return false;
            }
            i++;
        }
        return true;
    }
}
