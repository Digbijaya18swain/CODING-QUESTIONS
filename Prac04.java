import java.util.*;
public class Prac04 {
    public static void main(String[] args) {
       
        int count=0;

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the number");
             int n= sc.nextInt();
             for(int i=1;i<=n;i++){
             if(n%i==0){
                count++;

             }
             
            }
        }
        if(count==2) 
        {
            System.out.println("Prime number confirm");
            
        } else {
            System.out.println("This is not primne number");
            
        }






        
    }
    
}
