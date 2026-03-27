package Array;

public class TwoDArray {
    public static void main(String[] args) {
        int [][] arr = {{1,2,3},{4,5,6}};
        System.out.println(arr[0].length);

        int[][] array = {{1,2,3},{4,5,6},{7,8,9}};
        int i=0;
        while(i< array.length){
            int j = 0;
            while(j < array[i].length){
                System.out.print(array[i][j]+ " ");
                j++;
            }
            i++;
            System.out.println();
        }
    }
}
