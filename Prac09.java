import java.util.*;

public class Prac09 {
    public static void main(String arg[]){

        int[] c = new int[8];

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array");
        for(int i=0;i<c.length;i++){
            c[i]= sc.nextInt();
        }
        for(int i=0;i<c.length;i++){
            System.out.println(c[i]+   " ");
    
        }
        Arrays.sort(c);
        System.out.println("Sorted array");
        for(int i=0;i<c.length;i++){
            
        }
        System.out.println(Arrays.toString(c));

        // another way
        for(int i=0;i<arg.length;i++){
            for(int j=i+1;j<arg.length;j++){
                if(c[i]>c[j]){
                    int temp=c[i];
                    c[i]=c[j];
                    c[j]=temp;

                }
                
            }
        }
        for(int i=0;i<c.length;i++){
            System.out.println(c[i]+ " ");
        }
 



    }
    
}
