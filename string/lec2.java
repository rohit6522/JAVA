package string;

import java.util.Scanner;

public class lec2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String name = sc.nextLine();

        int i,n,ch;
        n = name.length();
        StringBuilder result = new StringBuilder();
        for(i=0;i<n;i++){
            ch=name.charAt(i);
            if(ch>=65 && ch <= 90){
                ch=ch+32;
            }else if(ch >= 97 && ch <= 122){
                ch=ch-32;
            }
            result.append((char)ch);

        }
        System.out.println(result);

        // char i;
        // for(i='a';i<='z';i++){
        //     System.out.print(i+" ");
        // }

        // for(i='A';i<='Z';i++){
        //     System.out.print(i+" ");
        // }

        // for(i=97;i<=122;i++){
        //     System.out.print((char)i+" ");
        // }

    }
}
