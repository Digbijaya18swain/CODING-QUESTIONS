import java.util.*;

public class Prac11 {
    public static void main(String arg[]){
Scanner sc = new Scanner(System.in);
        int size=5;
        int[] a = new int[size];
System.out.println("Enter the initial array");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
            

        }
        System.out.println(Arrays.toString(a));

        System.out.println("Enter item to add");
        int item = sc.nextInt();

        System.out.println("The location to enter the eleement");
        int loc = sc.nextInt();

        int[] newArray = new int[a.length+1];

        for(int i=0;i<newArray.length;i++){
            if(i<loc){
                newArray[i]= a[i];
            }
            else if(i==loc){
                newArray[i]=item;
            }

            else{
                newArray[i]=a[i-1];
            }
           System.out.println( Arrays.toString(newArray));

        }

       
        


        
        

    }
    
}
