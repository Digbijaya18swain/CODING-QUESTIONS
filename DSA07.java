import java.util.*;

public class DSA07 {

    //find the ni=umbers who have even number of digits
    public static void main(String arg[]){

        int[] arr={12,3,567,98,1234,0,32,456,987654};

        count_digits(arr);
        //System.out.println(ans);
        
    }
    public static int count_digits(int[] arr){
        ArrayList<Integer> evenDigits= new ArrayList<>();

        for(int num : arr){
            if(num==0){
                System.out.println("Number" +num+ "has 1 digit");
                continue;
            }
        
        int count=0;
    
        int tempnum=num;
        while(tempnum>0){
            count++;
            tempnum=tempnum/10;
        }
        System.out.println("Number " +num+ " has " +count+ " digits");
        if(count%2==0){
            evenDigits.add(num);
            System.out.println("Number has even count "); 
        }
        else{
            System.out.println("Number has odd count"); 

        }
        


        }
        return 0;
        
    }
    
        


    }

        
            
        
    
    
    
        
    













    
    

