import java.util.*;
//WAP TO CLASSIFY NUMBERS AS ODD OR E VEN
public class Prac01 {
    public static void main(String arg[]){
        System.out.println("Enter the count of numbers");
        Scanner sc = new Scanner(System.in);

        int a= sc.nextInt();

        System.out.println("Enter the numbers");

        for(int i=0;i<=a;i++){
            int num= sc.nextInt();

            if(num==0){
                System.out.println("This is Zero the neutral " +num);
            }
            else if(num%2==0){
                System.out.println("This is even " +num);
            }
            else{
                System.out.println("This is odd " +num);
            }
        
                
            }

        }
        

    }

    

