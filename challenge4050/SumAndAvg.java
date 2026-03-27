package challenge4050;

public class SumAndAvg {
    public static void main(String[] args) {
        System.out.println("Welcome in Array Problems: ");
        int[] numArray = ArrayUtility.inputArray();
        int sum = sum(numArray);
        int avg = average(numArray);

        System.out.println("Sum of the number is "+sum);
        System.out.println("Average of the number: "+avg);

    }

    public static int  sum(int[] numArray){
        int sum=0;
        for(int i=0;i<numArray.length;i++){
            sum+=numArray[i];
        }
        return  sum;
    }

    public static int   average(int[] numArray){
        int sum = sum(numArray);

        return (sum/numArray.length);
    }
}
