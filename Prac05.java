
import java.util.Scanner;

public class Prac05 {

    public static boolean isPrime(int num){

        if(num==2){
          return false;

        }
        if(num==0){
            return false;
           
        }
        if(num%2==0){
            return false;
        }
        for(int i=3;i*i<=num;i=i+2){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        System.out.println("Enter two number between whom you want to locate the prime numbers");
        System.out.println("Enter the first number");
        int a= sc.nextInt();
        System.out.println("Enter the second number");
        int b= sc.nextInt();

        if(a>b){
            System.out.println("first we have to fix it");

            int temp =a;
            a=b;
            b=temp;
        }
        System.out.println("Prime numbers found between " +a+ "and" +b+ "are");

        for(int i=a;i<=b;i++){

            if(isPrime(i)){
                  System.out.println( i);
                
           

        }
      
        
    }
    
}
}
    

