package challenge2839;

import java.util.Scanner;

public class LcmOfTwoNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n number: ");
        int first = sc.nextInt();
        System.out.print("Enter m number: ");
        int second = sc.nextInt();

        int x = LcmOfTwoNum(first,second);
        System.out.println("LCM of two number "+x);
    }

    public static int LcmOfTwoNum(int first , int second){
        for(int i=1;i<=second;i++){
            int factor = first * i;
            if(factor % second == 0){
                return  factor;
            }
        }
        return 0;
    }

}
