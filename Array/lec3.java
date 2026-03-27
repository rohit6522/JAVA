package array;

import java.util.*;
public class lec3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int j;
        for( j=0;j<n;j++){
            if((n+j)%2==0){
                System.out.print("1");
            }else{
                System.out.print("0");

            }
            System.out.println();
        }
    }
}
