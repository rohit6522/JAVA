
import java.util.Scanner;


public class nonStaticMethod {
        String check(int num){
        if(num==0){
            return "Zero";
        }else if (num>0) {
            return "Positive";
        }
        else{
            return "Negative";
        }
    }
    public static  void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a number: -");
            int n = sc.nextInt();
            nonStaticMethod obj = new nonStaticMethod();
            System.out.println(obj.check(n));

        }
}

