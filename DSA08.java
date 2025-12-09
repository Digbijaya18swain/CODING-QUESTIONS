import java.util.Arrays;

public class DSA08 {
    // Sum of every row of a 2D array
    public static void main(String arg[]) {
        int[][] arr = {
            {12, 1, 3},
            {23, 21, 2,9},
            {45, 32, 11}
        };

        System.out.println("2D Array: " + Arrays.deepToString(arr));
        int[] rowSums = getRowSums(arr);
        System.out.println("Row Sums: " + Arrays.toString(rowSums));
        
        // Display each row sum separately
        System.out.println("\nDetailed breakdown:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Row " + (i) + ": " + Arrays.toString(arr[i]) + " = " + rowSums[i]);
        }
    }

    static int[] getRowSums(int[][] arr) {
        int[] sums = new int[arr.length];
        for (int row = 0; row < arr.length; row++) {
            int sum = 0;
            for (int col = 0; col < arr[row].length; col++) {
                sum += arr[row][col];
            }
            sums[row] = sum;
        }
        return sums;
    }
}
