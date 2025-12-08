
import java.util.*;

public class Prac06 {
    public static void main(String arg[]){
        int size=8;
        int sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements of array");

        int a[]= new int[size];
        for(int i=0;i<size;i++){
            a[i]=sc.nextInt();
            sum= sum+a[i];
        }
        System.out.println("Print the array elemnts");
        for(int i=0;i<size;i++){
            
        }
        System.out.println( " Th Array is"+Arrays.toString(a));
        System.out.println("The sum of Array is" +sum);

        /*for(int b : a ){
         System.out.println(b);
        }*/





    }
    
}
