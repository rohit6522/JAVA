
import  java.util.Scanner;

public class vowel {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o'|| s.charAt(i)=='o'){
                count++;
            }
        }
        System.out.println("Vowel is "+count);

    }
}
