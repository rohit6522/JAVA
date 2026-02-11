
import java.util.Scanner;

public class third {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number");
        int n = sc.nextInt();

        for(int i=1;i<=10;i++){
            System.out.print(n+" x " +i + "="+(n*i));
        }
    }
}
