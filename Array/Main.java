package Array;

public class Main{
    public static void main(String[] args) {

        int[] marks = new int[5];
        marks[0] = 24;
        marks[1] = 25;

        // System.out.println(marks[0]);
        // System.out.println(marks[1]);


        int[] arr = {2,3,4,5,6};
        int index=0;
        while(index < arr.length){
            System.out.println(arr[index]);
            index++;
        }

        String[] strarr = new String[5];

        strarr[0] = "Hello";

        String[] newStr = {"Hello","Rohit","Kumar"};
        System.out.println(newStr.length);


    }
}