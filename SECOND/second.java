import java.util.Scanner;

public class second {
    static  boolean check(int num){
        if(num %2==0){
            return true;
        }else{
            return false;
        }
    }
    public static void main (String[] args){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :- ");

        int b = sc.nextInt();
        if(check(b)){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
    }
}
