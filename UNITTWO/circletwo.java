package UNITTWO;
import java.util.Scanner;

public class circletwo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        circle c = new circle(a);
        System.out.println("Area "+ c.area());

    }
}
