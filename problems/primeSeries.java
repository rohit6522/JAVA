package problems;

import java.util.*;
public class primeSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a,b,flag;
        a=sc.nextInt();
        b=sc.nextInt();
        for(int i=a;i<=b;i++){
            flag =1;
            for(int j=2;j<=i/2;j++){
                if(i%j==0){
                    flag=0;
                    break;
                }
            }
            if(flag==1)
                System.out.println(i+"");

        }

    }
}
