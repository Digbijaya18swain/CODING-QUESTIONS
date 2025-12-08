import java.util.*;

public class Prac10 {
    public static void main(String arg[]){
        int[] a1=new int[5];
       // int[] a2= new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements of 1st array");
        for(int i=0;i<a1.length;i++){
            a1[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(a1));
       /*  System.out.println("Enter the eleemnts of 2nd array");
        for(int i=0;i<a2.length;i++){
            a2[i]=sc.nextInt();
        }*/
        //boolean b = Arrays.equals(a1,a2);
        //System.out.println(b);
        System.out.println("the 2nd Array is");
        int[] a2= Arrays.copyOf(a1,5);
        System.out.println(Arrays.toString(a2));
         



    }
    
}
