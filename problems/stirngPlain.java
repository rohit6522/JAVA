package problems;
import java.util.Scanner;

public class stirngPlain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        StringBuilder result =  new StringBuilder();

        int n,i;
        char ch;
        n = name.length();
        for(i=n-1;i>=0;i--){
            ch = name.charAt(i);
            result.append(ch);
        }
        System.out.println(result);


    }
}
