import java.util.*;

public class Prac08 {
    //search aan element in array
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in); 
        int size=8;
        int count=0;
        int[] a= new int[size];
        
System.out.println("Enter the array elements");
        for(int i=0;i<a.length;i++){
            a[i]= sc.nextInt();
        }
        System.out.println("Enter the element you want to find");
        int n= sc.nextInt();

        for(int i=0;i<a.length;i++){
            if(a[i]==n){
                count++;
            }
        }
            
            if(count>0){
                System.out.println("Element found");
            }
            else{
                System.out.println("ERROR!!!");
                
            }
        
        


    }
}
