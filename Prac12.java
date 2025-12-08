import java.util.Arrays;
import java.util.Scanner;

public class Prac12{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = 5;
        int[] originalArray = new int[size];

        System.out.println("Enter the initial array:");
        for (int i = 0; i < originalArray.length; i++) {
            originalArray[i] = sc.nextInt();
        }
        System.out.println("Original Array: " + Arrays.toString(originalArray));

        System.out.println("Enter the index of the element to delete (0 to " + (size - 1) + "):");
        int indexToDelete = sc.nextInt();

        
        if (indexToDelete < 0 || indexToDelete >= size) {
            System.out.println("Invalid index! Please enter an index between 0 and " + (size - 1));
            return; 
        }

       
        int[] newArray = new int[size - 1];

        
        for (int i = 0, j = 0; i < originalArray.length; i++) {
            if (i != indexToDelete) {
                newArray[j++] = originalArray[i]; 
            }
        }

        
        System.out.println("Array after deletion: " + Arrays.toString(newArray));

        sc.close(); 
    }
}
