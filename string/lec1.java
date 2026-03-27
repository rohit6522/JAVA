package string;
import java.util.*;
public class lec1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        int n,i;
        char ch;
        StringBuilder result = new StringBuilder();
        n=name.length();

        for(i=0;i<n;i++){
            ch = name.charAt(i);
            if(Character.isUpperCase(ch)){

                ch=(Character.toLowerCase(ch));

            }else if(Character.isLowerCase(ch)){

                ch = (Character.toUpperCase(ch));
            }
            result.append(ch);
        }
        System.out.println(result);

    }
}
