// greatest integer
import java.util.Scanner;

public class Prac03 {
    public static void main(String arg[]){
        Scanner sc= new Scanner(System.in);
        int greatest_Integer= Integer.MIN_VALUE;
    
System.out.println("Enter the count of numbers you want to compare");
int n= sc.nextInt();
System.out.println("The numbers are");
for(int i=0;i<n;i++){
    int num=sc.nextInt();

    if(num>greatest_Integer){
        greatest_Integer=num;
    }
}
System.out.println("The greatest number is" +greatest_Integer);
        
    
    
    
    
    
    
    
    }
    
}
