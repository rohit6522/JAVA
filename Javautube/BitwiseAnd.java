import java.util.Scanner;

public class BitwiseAnd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a=sc.nextInt();
        
        // System.out.print("Enter a number: ");
        // int b=sc.nextInt();

        int result = ~a;
        System.out.println("result: "+result);
    }
}

