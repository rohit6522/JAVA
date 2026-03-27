package challenge4050;
import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputArray() {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Size of an Array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.print("Enter Array Number: ");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        return arr;
    }
}
