package challenge4050;
import java.util.Scanner;

public class Occurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to array occurrences");

        int[] arr = ArrayUtility.inputArray();
        System.out.print("Enter a number which u are found");
        int num = sc.nextInt();

        int occur = noOfOccurrences(arr,num);
        System.out.println("Your Element is found: "+ occur + " times in the array");
    }


    public static int noOfOccurrences(int[] arr, int num){
        int occur = 0;
        int i=0;
        while(i< arr.length){
            if(arr[i] == num){
                occur++;

            }
            i++;
        }
        return  occur;
    }
    
}
