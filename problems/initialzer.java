package problems;

import java.util.Scanner;

public class initialzer {

    static {
        System.out.println("String Program");
    }
    public static void main(String[] args) {
        String name;
        Scanner sc = new Scanner(System.in);
        name = sc.nextLine();
        System.out.println("Hello "+name);
    }
}
