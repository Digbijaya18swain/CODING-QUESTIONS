
import java.util.Arrays;

public class Prac07 {
    public static void main(String arg[]){
        String a[]= {"A","ABE","DJDFK","rcb"}; 
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.asList(a));
        System.out.println(Arrays.deepToString(a));

        for(int i=a.length-1;i>=0;i--){
            System.out.println(a[i]);
        }
        


       }


    
}
  